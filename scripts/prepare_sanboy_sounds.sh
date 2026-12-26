#!/usr/bin/env bash
set -euo pipefail
RESOURCE_DIR="src/main/resources/assets/lower_internet/sounds"
mkdir -p "$RESOURCE_DIR"
convert_to_mono_ogg() {
  local source="$1"
  local target="$2"
  ffmpeg -hide_banner -loglevel error -y -i "$source" \
    -vn -ac 1 -ar 44100 -c:a libvorbis -q:a 5 "$RESOURCE_DIR/$target"
}
# Passive ambient voice lines.
convert_to_mono_ogg "sanboy_ambient1.ogg" "sanboy_ambient1.ogg"
convert_to_mono_ogg "sanboy_ambient2.ogg" "sanboy_ambient2.ogg"
convert_to_mono_ogg "amniam.mp3" "sanboy_amniam.ogg"
# Reactions played when Sanboy is hit.
convert_to_mono_ogg "5bf3e466-7ab5-4656-9664-c55454fa986f.ogg" "sanboy_hurt1.ogg"
convert_to_mono_ogg "sanboy_ambient3.ogg" "sanboy_hurt2.ogg"
# Sound played when a selected trade cannot currently be completed.
convert_to_mono_ogg "sanboy_trade_failed.ogg" "sanboy_trade_failed.ogg"
# Sounds played when a player completes a successful trade.
convert_to_mono_ogg "sanboy_ambient4.ogg" "sanboy_trade1.ogg"
convert_to_mono_ogg "sanboy_hurt3.ogg" "sanboy_trade2.ogg"
# Sound played when Sanboy dies.
convert_to_mono_ogg "sanboy_death.ogg" "sanboy_death.ogg"
echo "Prepared Prophet Sanboy ambient, hurt, death and trade audio:"
ls -lh "$RESOURCE_DIR"
