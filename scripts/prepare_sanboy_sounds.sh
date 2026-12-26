#!/usr/bin/env bash
set -euo pipefail

RESOURCE_DIR="src/main/resources/assets/lower_internet/sounds"
mkdir -p "$RESOURCE_DIR"

# Minecraft's sound engine expects OGG Vorbis. Convert every supplied clip
# to mono Vorbis so positional audio works correctly in-game.
ffmpeg -hide_banner -loglevel error -y -i "sanboy_ambient1.ogg" \
  -vn -ac 1 -ar 44100 -c:a libvorbis -q:a 5 "$RESOURCE_DIR/sanboy_ambient1.ogg"

ffmpeg -hide_banner -loglevel error -y -i "sanboy_ambient2.ogg" \
  -vn -ac 1 -ar 44100 -c:a libvorbis -q:a 5 "$RESOURCE_DIR/sanboy_ambient2.ogg"

ffmpeg -hide_banner -loglevel error -y -i "amniam.mp3" \
  -vn -ac 1 -ar 44100 -c:a libvorbis -q:a 5 "$RESOURCE_DIR/sanboy_amniam.ogg"

echo "Prepared all three Prophet Sanboy ambient clips:"
ls -lh "$RESOURCE_DIR"
