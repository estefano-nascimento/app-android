package androidx.room;

/* JADX INFO: loaded from: classes6.dex */
public class RoomMasterTable {
    public static String ColorUtils(String str) {
        StringBuilder sb = new StringBuilder("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '");
        sb.append(str);
        sb.append("')");
        return sb.toString();
    }

    private RoomMasterTable() {
    }
}
