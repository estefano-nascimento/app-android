package androidx.appcompat.widget;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.database.DataSetObservable;
import android.os.AsyncTask;
import android.text.TextUtils;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
class ActivityChooserModel extends DataSetObservable {
    static final String FlutterError = "ActivityChooserModel";
    private static final Object ToggleMessageCompanion = new Object();
    private static final Map<String, ActivityChooserModel> WakelockPlusApi = new HashMap();
    final String ColorUtilsCompanion;
    final Context IsEnabledMessage;
    private OnChooseActivityListener Messages_gKt;
    private Intent WakelockPlusApiCodec;
    final Object ToggleMessage = new Object();
    final List<ActivityResolveInfo> IsEnabledMessageCompanion = new ArrayList();
    private final List<HistoricalRecord> WakelockPlusApiCompanioncodec2 = new ArrayList();
    private ActivitySorter WakelockPlusApiCompanion = new DefaultSorter();
    private int ArtificialStackFrames = 50;
    boolean ColorUtils = true;
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
    private boolean ICustomTabsCallback = false;

    public interface ActivityChooserModelClient {
    }

    public interface ActivitySorter {
        void IsEnabledMessage(List<ActivityResolveInfo> list, List<HistoricalRecord> list2);
    }

    public interface OnChooseActivityListener {
    }

    public static ActivityChooserModel IsEnabledMessage(Context context, String str) {
        ActivityChooserModel activityChooserModel;
        synchronized (ToggleMessageCompanion) {
            Map<String, ActivityChooserModel> map = WakelockPlusApi;
            activityChooserModel = map.get(str);
            if (activityChooserModel == null) {
                activityChooserModel = new ActivityChooserModel(context, str);
                map.put(str, activityChooserModel);
            }
        }
        return activityChooserModel;
    }

    private ActivityChooserModel(Context context, String str) {
        this.IsEnabledMessage = context.getApplicationContext();
        if (TextUtils.isEmpty(str) || str.endsWith(".xml")) {
            this.ColorUtilsCompanion = str;
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(".xml");
        this.ColorUtilsCompanion = sb.toString();
    }

    public final int ColorUtilsCompanion() {
        int size;
        synchronized (this.ToggleMessage) {
            ColorUtils();
            size = this.IsEnabledMessageCompanion.size();
        }
        return size;
    }

    public final ResolveInfo IsEnabledMessageCompanion(int i) {
        ResolveInfo resolveInfo;
        synchronized (this.ToggleMessage) {
            ColorUtils();
            resolveInfo = this.IsEnabledMessageCompanion.get(i).IsEnabledMessage;
        }
        return resolveInfo;
    }

    public final int ColorUtils(ResolveInfo resolveInfo) {
        synchronized (this.ToggleMessage) {
            ColorUtils();
            List<ActivityResolveInfo> list = this.IsEnabledMessageCompanion;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (list.get(i).IsEnabledMessage == resolveInfo) {
                    return i;
                }
            }
            return -1;
        }
    }

    public final Intent ColorUtils(int i) {
        synchronized (this.ToggleMessage) {
            if (this.WakelockPlusApiCodec == null) {
                return null;
            }
            ColorUtils();
            ActivityResolveInfo activityResolveInfo = this.IsEnabledMessageCompanion.get(i);
            ComponentName componentName = new ComponentName(activityResolveInfo.IsEnabledMessage.activityInfo.packageName, activityResolveInfo.IsEnabledMessage.activityInfo.name);
            Intent intent = new Intent(this.WakelockPlusApiCodec);
            intent.setComponent(componentName);
            if (this.Messages_gKt != null) {
                new Intent(intent);
            }
            ColorUtilsCompanion(new HistoricalRecord(componentName, System.currentTimeMillis(), 1.0f));
            return intent;
        }
    }

    public final ResolveInfo FlutterError() {
        synchronized (this.ToggleMessage) {
            ColorUtils();
            if (this.IsEnabledMessageCompanion.isEmpty()) {
                return null;
            }
            return this.IsEnabledMessageCompanion.get(0).IsEnabledMessage;
        }
    }

    public final int IsEnabledMessageCompanion() {
        int size;
        synchronized (this.ToggleMessage) {
            ColorUtils();
            size = this.WakelockPlusApiCompanioncodec2.size();
        }
        return size;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void ColorUtils() throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserModel.ColorUtils():void");
    }

    private boolean WakelockPlusApi() {
        if (this.WakelockPlusApiCompanion == null || this.WakelockPlusApiCodec == null || this.IsEnabledMessageCompanion.isEmpty() || this.WakelockPlusApiCompanioncodec2.isEmpty()) {
            return false;
        }
        this.WakelockPlusApiCompanion.IsEnabledMessage(this.IsEnabledMessageCompanion, Collections.unmodifiableList(this.WakelockPlusApiCompanioncodec2));
        return true;
    }

    final boolean ColorUtilsCompanion(HistoricalRecord historicalRecord) {
        boolean zAdd = this.WakelockPlusApiCompanioncodec2.add(historicalRecord);
        if (zAdd) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
            IsEnabledMessage();
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                if (this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0 = false;
                    if (!TextUtils.isEmpty(this.ColorUtilsCompanion)) {
                        new PersistHistoryAsyncTask().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new ArrayList(this.WakelockPlusApiCompanioncodec2), this.ColorUtilsCompanion);
                    }
                }
                WakelockPlusApi();
                notifyChanged();
            } else {
                throw new IllegalStateException("No preceding call to #readHistoricalData");
            }
        }
        return zAdd;
    }

    private void IsEnabledMessage() {
        int size = this.WakelockPlusApiCompanioncodec2.size() - this.ArtificialStackFrames;
        if (size <= 0) {
            return;
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
        for (int i = 0; i < size; i++) {
            this.WakelockPlusApiCompanioncodec2.remove(0);
        }
    }

    public static final class HistoricalRecord {
        public final long ColorUtilsCompanion;
        public final ComponentName FlutterError;
        public final float IsEnabledMessage;

        public HistoricalRecord(String str, long j, float f) {
            this(ComponentName.unflattenFromString(str), j, f);
        }

        public HistoricalRecord(ComponentName componentName, long j, float f) {
            this.FlutterError = componentName;
            this.ColorUtilsCompanion = j;
            this.IsEnabledMessage = f;
        }

        public final int hashCode() {
            ComponentName componentName = this.FlutterError;
            int iHashCode = componentName == null ? 0 : componentName.hashCode();
            long j = this.ColorUtilsCompanion;
            return ((((iHashCode + 31) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + Float.floatToIntBits(this.IsEnabledMessage);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            HistoricalRecord historicalRecord = (HistoricalRecord) obj;
            ComponentName componentName = this.FlutterError;
            if (componentName == null) {
                if (historicalRecord.FlutterError != null) {
                    return false;
                }
            } else if (!componentName.equals(historicalRecord.FlutterError)) {
                return false;
            }
            return this.ColorUtilsCompanion == historicalRecord.ColorUtilsCompanion && Float.floatToIntBits(this.IsEnabledMessage) == Float.floatToIntBits(historicalRecord.IsEnabledMessage);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("[; activity:");
            sb.append(this.FlutterError);
            sb.append("; time:");
            sb.append(this.ColorUtilsCompanion);
            sb.append("; weight:");
            sb.append(new BigDecimal(this.IsEnabledMessage));
            sb.append("]");
            return sb.toString();
        }
    }

    public static final class ActivityResolveInfo implements Comparable<ActivityResolveInfo> {
        public final ResolveInfo IsEnabledMessage;
        public float IsEnabledMessageCompanion;

        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(ActivityResolveInfo activityResolveInfo) {
            return Float.floatToIntBits(activityResolveInfo.IsEnabledMessageCompanion) - Float.floatToIntBits(this.IsEnabledMessageCompanion);
        }

        public ActivityResolveInfo(ResolveInfo resolveInfo) {
            this.IsEnabledMessage = resolveInfo;
        }

        public final int hashCode() {
            return Float.floatToIntBits(this.IsEnabledMessageCompanion) + 31;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && getClass() == obj.getClass() && Float.floatToIntBits(this.IsEnabledMessageCompanion) == Float.floatToIntBits(((ActivityResolveInfo) obj).IsEnabledMessageCompanion);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("[resolveInfo:");
            sb.append(this.IsEnabledMessage.toString());
            sb.append("; weight:");
            sb.append(new BigDecimal(this.IsEnabledMessageCompanion));
            sb.append("]");
            return sb.toString();
        }
    }

    static final class DefaultSorter implements ActivitySorter {
        private final Map<ComponentName, ActivityResolveInfo> IsEnabledMessageCompanion = new HashMap();

        DefaultSorter() {
        }

        @Override // androidx.appcompat.widget.ActivityChooserModel.ActivitySorter
        public final void IsEnabledMessage(List<ActivityResolveInfo> list, List<HistoricalRecord> list2) {
            Map<ComponentName, ActivityResolveInfo> map = this.IsEnabledMessageCompanion;
            map.clear();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ActivityResolveInfo activityResolveInfo = list.get(i);
                activityResolveInfo.IsEnabledMessageCompanion = 0.0f;
                map.put(new ComponentName(activityResolveInfo.IsEnabledMessage.activityInfo.packageName, activityResolveInfo.IsEnabledMessage.activityInfo.name), activityResolveInfo);
            }
            float f = 1.0f;
            for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
                HistoricalRecord historicalRecord = list2.get(size2);
                ActivityResolveInfo activityResolveInfo2 = map.get(historicalRecord.FlutterError);
                if (activityResolveInfo2 != null) {
                    activityResolveInfo2.IsEnabledMessageCompanion += historicalRecord.IsEnabledMessage * f;
                    f *= 0.95f;
                }
            }
            Collections.sort(list);
        }
    }

    final class PersistHistoryAsyncTask extends AsyncTask<Object, Void, Void> {
        PersistHistoryAsyncTask() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0095 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Void doInBackground(java.lang.Object... r14) {
            /*
                r13 = this;
                java.lang.String r0 = "historical-record"
                java.lang.String r1 = "historical-records"
                r2 = 0
                r3 = r14[r2]
                java.util.List r3 = (java.util.List) r3
                r4 = 1
                r14 = r14[r4]
                java.lang.String r14 = (java.lang.String) r14
                r5 = 0
                androidx.appcompat.widget.ActivityChooserModel r6 = androidx.appcompat.widget.ActivityChooserModel.this     // Catch: java.io.FileNotFoundException -> La3
                android.content.Context r6 = r6.IsEnabledMessage     // Catch: java.io.FileNotFoundException -> La3
                java.io.FileOutputStream r14 = r6.openFileOutput(r14, r2)     // Catch: java.io.FileNotFoundException -> La3
                org.xmlpull.v1.XmlSerializer r6 = android.util.Xml.newSerializer()
                r6.setOutput(r14, r5)     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6e java.lang.IllegalStateException -> L7b java.lang.IllegalArgumentException -> L88
                java.lang.String r7 = "UTF-8"
                java.lang.Boolean r8 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6e java.lang.IllegalStateException -> L7b java.lang.IllegalArgumentException -> L88
                r6.startDocument(r7, r8)     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6e java.lang.IllegalStateException -> L7b java.lang.IllegalArgumentException -> L88
                r6.startTag(r5, r1)     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6e java.lang.IllegalStateException -> L7b java.lang.IllegalArgumentException -> L88
                int r7 = r3.size()     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6e java.lang.IllegalStateException -> L7b java.lang.IllegalArgumentException -> L88
                r8 = r2
            L2d:
                if (r8 >= r7) goto L5f
                java.lang.Object r9 = r3.remove(r2)     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6e java.lang.IllegalStateException -> L7b java.lang.IllegalArgumentException -> L88
                androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord r9 = (androidx.appcompat.widget.ActivityChooserModel.HistoricalRecord) r9     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6e java.lang.IllegalStateException -> L7b java.lang.IllegalArgumentException -> L88
                r6.startTag(r5, r0)     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6e java.lang.IllegalStateException -> L7b java.lang.IllegalArgumentException -> L88
                android.content.ComponentName r10 = r9.FlutterError     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6e java.lang.IllegalStateException -> L7b java.lang.IllegalArgumentException -> L88
                java.lang.String r10 = r10.flattenToString()     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6e java.lang.IllegalStateException -> L7b java.lang.IllegalArgumentException -> L88
                java.lang.String r11 = "activity"
                r6.attribute(r5, r11, r10)     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6e java.lang.IllegalStateException -> L7b java.lang.IllegalArgumentException -> L88
                java.lang.String r10 = "time"
                long r11 = r9.ColorUtilsCompanion     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6e java.lang.IllegalStateException -> L7b java.lang.IllegalArgumentException -> L88
                java.lang.String r11 = java.lang.String.valueOf(r11)     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6e java.lang.IllegalStateException -> L7b java.lang.IllegalArgumentException -> L88
                r6.attribute(r5, r10, r11)     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6e java.lang.IllegalStateException -> L7b java.lang.IllegalArgumentException -> L88
                java.lang.String r10 = "weight"
                float r9 = r9.IsEnabledMessage     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6e java.lang.IllegalStateException -> L7b java.lang.IllegalArgumentException -> L88
                java.lang.String r9 = java.lang.String.valueOf(r9)     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6e java.lang.IllegalStateException -> L7b java.lang.IllegalArgumentException -> L88
                r6.attribute(r5, r10, r9)     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6e java.lang.IllegalStateException -> L7b java.lang.IllegalArgumentException -> L88
                r6.endTag(r5, r0)     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6e java.lang.IllegalStateException -> L7b java.lang.IllegalArgumentException -> L88
                int r8 = r8 + 1
                goto L2d
            L5f:
                r6.endTag(r5, r1)     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6e java.lang.IllegalStateException -> L7b java.lang.IllegalArgumentException -> L88
                r6.endDocument()     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6e java.lang.IllegalStateException -> L7b java.lang.IllegalArgumentException -> L88
                androidx.appcompat.widget.ActivityChooserModel r0 = androidx.appcompat.widget.ActivityChooserModel.this
                r0.ColorUtils = r4
                if (r14 == 0) goto L98
                goto L95
            L6c:
                r0 = move-exception
                goto L99
            L6e:
                java.lang.String r0 = androidx.appcompat.widget.ActivityChooserModel.FlutterError     // Catch: java.lang.Throwable -> L6c
                androidx.appcompat.widget.ActivityChooserModel r0 = androidx.appcompat.widget.ActivityChooserModel.this     // Catch: java.lang.Throwable -> L6c
                java.lang.String r0 = r0.ColorUtilsCompanion     // Catch: java.lang.Throwable -> L6c
                androidx.appcompat.widget.ActivityChooserModel r0 = androidx.appcompat.widget.ActivityChooserModel.this
                r0.ColorUtils = r4
                if (r14 == 0) goto L98
                goto L95
            L7b:
                java.lang.String r0 = androidx.appcompat.widget.ActivityChooserModel.FlutterError     // Catch: java.lang.Throwable -> L6c
                androidx.appcompat.widget.ActivityChooserModel r0 = androidx.appcompat.widget.ActivityChooserModel.this     // Catch: java.lang.Throwable -> L6c
                java.lang.String r0 = r0.ColorUtilsCompanion     // Catch: java.lang.Throwable -> L6c
                androidx.appcompat.widget.ActivityChooserModel r0 = androidx.appcompat.widget.ActivityChooserModel.this
                r0.ColorUtils = r4
                if (r14 == 0) goto L98
                goto L95
            L88:
                java.lang.String r0 = androidx.appcompat.widget.ActivityChooserModel.FlutterError     // Catch: java.lang.Throwable -> L6c
                androidx.appcompat.widget.ActivityChooserModel r0 = androidx.appcompat.widget.ActivityChooserModel.this     // Catch: java.lang.Throwable -> L6c
                java.lang.String r0 = r0.ColorUtilsCompanion     // Catch: java.lang.Throwable -> L6c
                androidx.appcompat.widget.ActivityChooserModel r0 = androidx.appcompat.widget.ActivityChooserModel.this
                r0.ColorUtils = r4
                if (r14 != 0) goto L95
                goto L98
            L95:
                r14.close()     // Catch: java.io.IOException -> L98
            L98:
                return r5
            L99:
                androidx.appcompat.widget.ActivityChooserModel r1 = androidx.appcompat.widget.ActivityChooserModel.this
                r1.ColorUtils = r4
                if (r14 == 0) goto La2
                r14.close()     // Catch: java.io.IOException -> La2
            La2:
                throw r0
            La3:
                java.lang.String r14 = androidx.appcompat.widget.ActivityChooserModel.FlutterError
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserModel.PersistHistoryAsyncTask.doInBackground(java.lang.Object[]):java.lang.Void");
        }
    }
}
