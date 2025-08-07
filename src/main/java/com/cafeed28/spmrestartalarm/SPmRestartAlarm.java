package com.cafeed28.spmrestartalarm;

import static net.fabricmc.fabric.api.client.command.v2.ClientCommandManager.literal;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class SPmRestartAlarm implements ModInitializer {
    public static final String MOD_ID = "spmrestartalarm";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static final ZoneId TIME_ZONE = ZoneId.of("Europe/Moscow");
    private static final long TIME_PERIOD = TimeUnit.HOURS.toSeconds(4);
    // private static final long TIME_PERIOD = TimeUnit.MINUTES.toSeconds(4); // todo make some build flag to toggle this

    private static final String KORNEPLOD_MESSAGE_AUTHOR = "[Виктор Корнеплод] ";
    private static final String KORNEPLOD_MESSAGE = "Здравствуйте, приближается некий рестарт!";

    private static final ScheduledExecutorService mScheduler = Executors.newSingleThreadScheduledExecutor();

    private Alarm mAlarm;

    @Override
    public void onInitialize() {
        mAlarm = new Alarm();

        if (false) { // todo make some build flag to toggle this
            ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
                dispatcher.register(literal("korneplod").executes(context -> {
                    LOGGER.info("playing alarm due to /korneplod");
                    mAlarm.play();
                    return 1;
                }));
            });
        }

        Runnable task = () -> {
            if (!Utils.isOnAllowedServer()) return;

            ZonedDateTime now = ZonedDateTime.now(TIME_ZONE);
            LOGGER.info("playing alarm due to timer: {}", now);
            mAlarm.play();
        };

        long initialDelay = PeriodTask.computeInitialDelay(TIME_ZONE);
        mScheduler.scheduleAtFixedRate(task, initialDelay, TIME_PERIOD, TimeUnit.SECONDS);
        LOGGER.info("scheduled task, initial: {}s ({}m), period: {}s ({}m)",
                initialDelay, TimeUnit.SECONDS.toMinutes(initialDelay),
                TIME_PERIOD, TimeUnit.SECONDS.toMinutes(TIME_PERIOD)
        );

        ClientReceiveMessageEvents.GAME.register((text, overlay) -> {
            var siblings = text.getSiblings();
            if (siblings.size() != 2) return;

            var siblingAuthor = siblings.get(0);
            if (!Utils.textEqual(siblingAuthor, KORNEPLOD_MESSAGE_AUTHOR)) return;

            var siblingContent = siblings.get(1);
            if (!Utils.textEqual(siblingContent, KORNEPLOD_MESSAGE)) return;

            LOGGER.info("found korneplod message");
            if (mAlarm.isPlaying()) {
                LOGGER.info("alarm already playing");
            } else {
                LOGGER.info("playing alarm due to korneplod");
                mAlarm.play();
            }
        });
    }
}