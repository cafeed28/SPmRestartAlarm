package com.cafeed28.spmrestartalarm;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.lwjgl.glfw.GLFW;

// todo: thread safety
public class Alarm implements ClientTickEvents.StartTick {
    private final MinecraftClient mc = MinecraftClient.getInstance();
    private final Text KORNEPLOD_TITLE = Text.literal("VIKTOR KORNEPLOD").formatted(Formatting.RED, Formatting.BOLD);

    private final Thingamabob mSoundThingamabob = new Thingamabob(15, 100, this::onDoSound);
    private final Thingamabob mTextThingamabob = new Thingamabob(5, Utils.ticksToTime(24), this::onDoText);

    public Alarm() {
        ClientTickEvents.START_CLIENT_TICK.register(this);
    }

    public void play() {
        GLFW.glfwRequestWindowAttention(mc.getWindow().getHandle());
        mSoundThingamabob.start();
        mTextThingamabob.start();
    }

    public void stop() {
        mSoundThingamabob.stop();
        mTextThingamabob.stop();
    }

    public boolean isPlaying() {
        return mSoundThingamabob.isRunning() || mTextThingamabob.isRunning();
    }

    @Override
    public void onStartTick(MinecraftClient client) {
        mSoundThingamabob.tick();
        mTextThingamabob.tick();
    }

    private Void onDoSound(int tick) {
//        SoundEvent event = tick % 2 == 0 ? SoundEvents.BLOCK_ANVIL_LAND : SoundEvents.BLOCK_BELL_USE;
        SoundEvent event = SoundEvents.BLOCK_ANVIL_LAND;
        mc.getSoundManager().play(PositionedSoundInstance.master(event, 1.0f, 1.0f));
        mc.getSoundManager().play(PositionedSoundInstance.master(event, 1.0f, 1.0f));

        return null;
    }

    private Void onDoText(int tick) {
        mc.inGameHud.setTitleTicks(8, 8, 8);
        mc.inGameHud.setTitle(KORNEPLOD_TITLE);

        return null;
    }
}
