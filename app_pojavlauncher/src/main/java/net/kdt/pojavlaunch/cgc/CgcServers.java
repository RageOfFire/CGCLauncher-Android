package net.kdt.pojavlaunch.cgc;

import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 * Port of CGCLauncher (desktop) ServerListService: seeds the vanilla client's servers.dat
 * (uncompressed binary NBT) so a fresh install already lists the CrystalGemCraft server.
 * Only writes when servers.dat does not exist, so the player's own edits are never overwritten.
 */
public final class CgcServers {
    public static final String[][] DEFAULT_SERVERS = {
            {"CrystalGemCraft", "mc.crystalgemcraft.com"},
    };

    private static final int TAG_END = 0, TAG_STRING = 8, TAG_LIST = 9, TAG_COMPOUND = 10;

    private CgcServers() {}

    public static void ensureDefaultServers(File gameDir) {
        try {
            File file = new File(gameDir, "servers.dat");
            if (file.exists()) return;
            if (!gameDir.isDirectory() && !gameDir.mkdirs()) return;
            write(file, DEFAULT_SERVERS);
        } catch (IOException | RuntimeException e) {
            // Never block game launch because of the server list.
            android.util.Log.w("CgcServers", "Could not seed servers.dat", e);
        }
    }

    static void write(File file, String[][] servers) throws IOException {
        try (DataOutputStream out = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(file)))) {
            out.writeByte(TAG_COMPOUND); out.writeUTF("");        // unnamed root compound
            out.writeByte(TAG_LIST);     out.writeUTF("servers");
            out.writeByte(TAG_COMPOUND); out.writeInt(servers.length);
            for (String[] s : servers) {
                out.writeByte(TAG_STRING); out.writeUTF("name"); out.writeUTF(s[0]);
                out.writeByte(TAG_STRING); out.writeUTF("ip");   out.writeUTF(s[1]);
                out.writeByte(TAG_END);
            }
            out.writeByte(TAG_END);
        }
    }
}
