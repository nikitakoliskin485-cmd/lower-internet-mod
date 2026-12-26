package ua.lowerinternet.entity;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.npc.villager.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MerchantMenu;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.sounds.SoundEvent;
import ua.lowerinternet.sound.ProphetSanboySounds;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.item.trading.MerchantOffers;
import net.minecraft.world.level.Level;
import ua.lowerinternet.ModItems;

/** Passive, persistent village merchant with a generous health pool. */
public final class ProphetSanboyEntity extends AbstractVillager {
    private boolean lastTradeUnavailable;
    public ProphetSanboyEntity(EntityType<? extends ProphetSanboyEntity> type, Level level) {
        super(type, level);
        this.setPersistenceRequired();
    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 500.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.20D)
                .add(Attributes.FOLLOW_RANGE, 32.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0D);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide()) return;

        Player trader = this.getTradingPlayer();
        if (trader == null || !(trader.containerMenu instanceof MerchantMenu menu)) {
            this.lastTradeUnavailable = false;
            return;
        }

        // An empty result slot means the selected offer cannot currently be completed.
        boolean unavailable = !menu.getSlot(2).hasItem();
        if (unavailable && !this.lastTradeUnavailable) {
            this.level().playSound(null, this.blockPosition(),
                    ProphetSanboySounds.FAILED_TRADE, SoundSource.NEUTRAL, 1.0F, 1.0F);
        }
        this.lastTradeUnavailable = unavailable;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        // The sounds.json entry randomly chooses one of the supplied reactions.
        return ProphetSanboySounds.HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return ProphetSanboySounds.DEATH;
    }

    @Override
    public SoundEvent getNotifyTradeSound() {
        // MerchantMenu plays this only after the player takes a successful trade result.
        return ProphetSanboySounds.TRADE;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        // Ambient voice lines are played by the normal mob ambient scheduler.
        // Stay quiet while the trading screen is open.
        return this.isTrading() ? null : ProphetSanboySounds.AMBIENT;
    }

    @Override
    public int getAmbientSoundInterval() {
        // 260-479 ticks between ambient checks, plus vanilla's randomized delay.
        return 260 + this.getRandom().nextInt(220);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new RandomStrollGoal(this, 0.55D));
        this.goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 12.0F));
        this.goalSelector.addGoal(3, new RandomLookAroundGoal(this));
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (this.level().isClientSide()) {
            return InteractionResult.SUCCESS;
        }

        if (player instanceof ServerPlayer) {
            if (this.offers == null) {
                this.updateTrades((ServerLevel) this.level());
            }

            this.setTradingPlayer(player);
            this.openTradingScreen(
                    player,
                    Component.translatable("entity.lower_internet.prophet_sanboy"),
                    1
            );
            return InteractionResult.SUCCESS;
        }

        return InteractionResult.PASS;
    }

    @Override
    protected void updateTrades(ServerLevel level) {
        if (this.offers != null) {
            return;
        }

        MerchantOffers offers = new MerchantOffers();
        addDiscTrade(offers, 12, 16, Items.MUSIC_DISC_13);
        addDiscTrade(offers, 12, 16, Items.MUSIC_DISC_CAT);
        addDiscTrade(offers, 12, 16, Items.MUSIC_DISC_BLOCKS);
        addDiscTrade(offers, 12, 16, Items.MUSIC_DISC_CHIRP);
        addDiscTrade(offers, 12, 16, Items.MUSIC_DISC_STAL);
        addDiscTrade(offers, 12, 16, Items.MUSIC_DISC_WAIT);
        addDiscTrade(offers, 24, 8, Items.MUSIC_DISC_PIGSTEP);
        addDiscTrade(offers, 24, 8, Items.MUSIC_DISC_OTHERSIDE);
        addDiscTrade(offers, 24, 8, Items.MUSIC_DISC_RELIC);
        addDiscTrade(offers, 24, 8, Items.MUSIC_DISC_PRECIPICE);
        addDiscTrade(offers, 32, 6, Items.MUSIC_DISC_CREATOR);
        this.offers = offers;
    }

    private static void addDiscTrade(MerchantOffers offers, int tomatoCost, int maxUses, Item disc) {
        offers.add(new MerchantOffer(
                new ItemCost(ModItems.TOMATO, tomatoCost),
                new ItemStack(disc),
                maxUses,
                3,
                0.05F
        ));
    }

    @Override
    protected void rewardTradeXp(MerchantOffer offer) {
        // Sanboy uses fixed offers and does not level up like a villager.
    }

    @Override
    public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob partner) {
        return null;
    }

    @Override
    public boolean removeWhenFarAway(double distanceSquared) {
        return false;
    }
}
