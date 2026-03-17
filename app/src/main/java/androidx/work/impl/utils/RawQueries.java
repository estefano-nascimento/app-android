package androidx.work.impl.utils;

import androidx.sqlite.db.SimpleSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.work.WorkInfo;
import androidx.work.WorkQuery;
import androidx.work.impl.model.WorkTypeConverters;
import com.dynatrace.android.agent.Global;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public final class RawQueries {
    private RawQueries() {
    }

    public static SupportSQLiteQuery IsEnabledMessageCompanion(WorkQuery workQuery) {
        String str;
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder("SELECT * FROM workspec");
        List<WorkInfo.State> list = workQuery.IsEnabledMessageCompanion;
        String str2 = " AND";
        if (list.isEmpty()) {
            str = " WHERE";
        } else {
            ArrayList arrayList2 = new ArrayList(list.size());
            Iterator<WorkInfo.State> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(Integer.valueOf(WorkTypeConverters.IsEnabledMessage(it.next())));
            }
            sb.append(" WHERE state IN (");
            ColorUtils(sb, arrayList2.size());
            sb.append(")");
            arrayList.addAll(arrayList2);
            str = " AND";
        }
        List<UUID> list2 = workQuery.FlutterError;
        if (!list2.isEmpty()) {
            ArrayList arrayList3 = new ArrayList(list2.size());
            Iterator<UUID> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(it2.next().toString());
            }
            sb.append(str);
            sb.append(" id IN (");
            ColorUtils(sb, list2.size());
            sb.append(")");
            arrayList.addAll(arrayList3);
            str = " AND";
        }
        List<String> list3 = workQuery.IsEnabledMessage;
        if (list3.isEmpty()) {
            str2 = str;
        } else {
            sb.append(str);
            sb.append(" id IN (SELECT work_spec_id FROM worktag WHERE tag IN (");
            ColorUtils(sb, list3.size());
            sb.append("))");
            arrayList.addAll(list3);
        }
        List<String> list4 = workQuery.ColorUtilsCompanion;
        if (!list4.isEmpty()) {
            sb.append(str2);
            sb.append(" id IN (SELECT work_spec_id FROM workname WHERE name IN (");
            ColorUtils(sb, list4.size());
            sb.append("))");
            arrayList.addAll(list4);
        }
        sb.append(Global.SEMICOLON);
        return new SimpleSQLiteQuery(sb.toString(), arrayList.toArray());
    }

    private static void ColorUtils(StringBuilder sb, int i) {
        if (i <= 0) {
            return;
        }
        sb.append(Global.QUESTION);
        for (int i2 = 1; i2 < i; i2++) {
            sb.append(",");
            sb.append(Global.QUESTION);
        }
    }
}
