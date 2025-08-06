package com.cafeed28.spmrestartalarm;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.text.PlainTextContent;
import net.minecraft.text.Text;

import java.util.Arrays;
import java.util.List;

public class Utils {
    // https://github.com/Zadudoder/SPmHelper/blob/8b756bbd49618714a9d05b1d0daa9e40435b3608/src/main/java/zadudoder/spmhelper/utils/Misc.java#L70
    public static final List<String> ALLOWED_SERVERS = Arrays.asList(
            "spm.spworlds.org",
            "spm.spworlds.ru"
    );

    public static final long TICK_INTERVAL = 1000 / 20;

    public static boolean isOnAllowedServer() {
        MinecraftClient client = MinecraftClient.getInstance();
        ServerInfo serverInfo = client.getCurrentServerEntry();
        if (serverInfo == null) {
            return false;
        }

        String domain = serverInfo.address.split(":")[0];
        return ALLOWED_SERVERS.stream().anyMatch(allowed -> domain.equals(allowed));
    }

    public static long ticksToTime(int ticks) {
        return TICK_INTERVAL * ticks;
    }

    public static int timeToTicks(long time) {
        return (int) (0.5f + (float) time / TICK_INTERVAL);
    }

    public static boolean textEqual(Text text, String string) {
        var content = text.getContent();
        if (content instanceof PlainTextContent plainTextContent) {
            var textString = plainTextContent.string();
            if (textString != null) {
                return textString.equals(string);
            }
        }

        return false;
    }
}
