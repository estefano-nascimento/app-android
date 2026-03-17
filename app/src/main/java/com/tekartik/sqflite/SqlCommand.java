package com.tekartik.sqflite;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class SqlCommand {
    public final List<Object> IsEnabledMessage;
    public final String IsEnabledMessageCompanion;

    public SqlCommand(String str, List<Object> list) {
        this.IsEnabledMessageCompanion = str;
        this.IsEnabledMessage = list == null ? new ArrayList<>() : list;
    }

    static Object IsEnabledMessageCompanion(Object obj) {
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof List)) {
            return obj;
        }
        List list = (List) obj;
        byte[] bArr = new byte[list.size()];
        for (int i = 0; i < list.size(); i++) {
            bArr[i] = (byte) ((Integer) list.get(i)).intValue();
        }
        return bArr;
    }

    static Object[] ColorUtils(List<Object> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<Object> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(IsEnabledMessageCompanion(it.next()));
            }
        }
        return arrayList.toArray(new Object[0]);
    }

    public String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        sb.append(this.IsEnabledMessageCompanion);
        List<Object> list = this.IsEnabledMessage;
        if (list == null || list.isEmpty()) {
            string = "";
        } else {
            StringBuilder sb2 = new StringBuilder(" ");
            sb2.append(this.IsEnabledMessage);
            string = sb2.toString();
        }
        sb.append(string);
        return sb.toString();
    }

    public int hashCode() {
        String str = this.IsEnabledMessageCompanion;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SqlCommand)) {
            return false;
        }
        SqlCommand sqlCommand = (SqlCommand) obj;
        String str = this.IsEnabledMessageCompanion;
        if (str != null) {
            if (!str.equals(sqlCommand.IsEnabledMessageCompanion)) {
                return false;
            }
        } else if (sqlCommand.IsEnabledMessageCompanion != null) {
            return false;
        }
        if (this.IsEnabledMessage.size() != sqlCommand.IsEnabledMessage.size()) {
            return false;
        }
        for (int i = 0; i < this.IsEnabledMessage.size(); i++) {
            if ((this.IsEnabledMessage.get(i) instanceof byte[]) && (sqlCommand.IsEnabledMessage.get(i) instanceof byte[])) {
                if (!Arrays.equals((byte[]) this.IsEnabledMessage.get(i), (byte[]) sqlCommand.IsEnabledMessage.get(i))) {
                    return false;
                }
            } else if (!this.IsEnabledMessage.get(i).equals(sqlCommand.IsEnabledMessage.get(i))) {
                return false;
            }
        }
        return true;
    }
}
