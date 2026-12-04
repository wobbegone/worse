#!/usr/bin/env bash
# Temporary helper: print signatures of the Minecraft classes Poinpow touches, from the jar Loom cached.
set -u
JAR=""
for j in $(find "$HOME/.gradle" -name '*.jar' -path '*loom*' 2>/dev/null); do
  if unzip -l "$j" 2>/dev/null | grep -q 'net/minecraft/client/Minecraft.class'; then JAR="$j"; break; fi
done
echo "MC_JAR=$JAR"
[ -z "$JAR" ] && { echo "no minecraft jar found"; exit 0; }
LIST=$(unzip -Z1 "$JAR" '*.class')

# show SimpleName [member-regex]  -> javap -p, optionally filtered
show() {
  local name="$1" re="${2:-}"
  for path in $(echo "$LIST" | grep -E "(^|/)${name}\.class$" | grep '^net/minecraft/' | sed 's/\.class$//'); do
    echo "=================== ${path//\//.}"
    if [ -n "$re" ]; then javap -p -cp "$JAR" "${path//\//.}" 2>&1 | grep -E "class |interface |enum |$re"
    else javap -p -cp "$JAR" "${path//\//.}" 2>&1; fi
  done
}

# where did the old InGameHud / BossBarHud / ChatHud / ItemFrame renderer go?
echo "#### class locations"
echo "$LIST" | grep -E '/(Gui|GuiGraphicsExtractor|ChatComponent|BossHealthOverlay|BossOverlay|LerpingBossEvent|AbstractContainerScreen|ChatScreen|ItemFrameRenderer|ItemFrameRenderState|ClientboundSoundPacket|ClientPacketListener|ItemLore|GuiMessageTag|MessageSignature|ClientSuggestionProvider|SubmitNodeCollector|CameraRenderState)\.class$'

show Minecraft 'gui|gameMode|getConnection|isLocalServer|hasSingleplayerServer|getCurrentServer|player;|getInstance'
show Gui
show ChatComponent
show BossHealthOverlay
show LerpingBossEvent
show AbstractContainerScreen 'Slot|slot|render|extract'
show ChatScreen 'handle|send|chat|Chat'
show ItemFrameRenderer
show ItemFrameRenderState
show ClientboundSoundPacket
show ClientPacketListener 'handleSound|sendCommand|sendChat|getCommands|Sound'
show LocalPlayer 'connection|displayClientMessage|getInventory|getUsedItemHand|level|sendSystemMessage|getScoreboard|Scoreboard'
show MultiPlayerGameMode 'useItem|getPlayerMode'
show Inventory 'getItem|setSelectedSlot|getSelectedSlot|SelectedSlot'
show Slot 'getItem|set\('
show ItemLore
show ServerData 'ip|address'
show Scoreboard 'getObjectives|getDisplayObjective'
show Objective 'getDisplayName'
show Style 'withColor|withBold|withItalic|withUnderlined|withClickEvent|withHoverEvent|EMPTY'
show Component 'literal|toFlatList|getString|tryCollapseToString|getContents'
show MutableComponent 'withStyle|append'
show ItemStack 'getHoverName|getDisplayName|set\(|getItem\('
show Item 'getDefaultInstance'
show Holder 'getRegisteredName|getRegisteredName'
show ClientCommandRegistrationCallback
show Player 'displayClientMessage|sendSystemMessage|getInventory|getName'
show Entity 'level\(\)|getName\(|getScoreboard'
show Level 'getScoreboard'
show Hud
show GuiMessage
show PoseStack
show Items 'GLASS_PANE|STAINED_GLASS'
show ColorCollection
show DyeColor 'BLACK'
