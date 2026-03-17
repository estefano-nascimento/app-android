package androidx.localbroadcastmanager.content;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class LocalBroadcastManager {
    private static LocalBroadcastManager ColorUtilsCompanion;
    private static final Object FlutterError = new Object();
    final Context ColorUtils;
    private final Handler Messages_gKt;
    final HashMap<BroadcastReceiver, ArrayList<ReceiverRecord>> IsEnabledMessageCompanion = new HashMap<>();
    private final HashMap<String, ArrayList<ReceiverRecord>> WakelockPlusApiCompanion = new HashMap<>();
    final ArrayList<BroadcastRecord> IsEnabledMessage = new ArrayList<>();

    /* JADX INFO: loaded from: classes2.dex */
    static final class ReceiverRecord {
        boolean ColorUtils;
        final BroadcastReceiver FlutterError;
        final IntentFilter IsEnabledMessage;
        boolean IsEnabledMessageCompanion;

        ReceiverRecord(IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
            this.IsEnabledMessage = intentFilter;
            this.FlutterError = broadcastReceiver;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder(128);
            sb.append("Receiver{");
            sb.append(this.FlutterError);
            sb.append(" filter=");
            sb.append(this.IsEnabledMessage);
            if (this.IsEnabledMessageCompanion) {
                sb.append(" DEAD");
            }
            sb.append("}");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class BroadcastRecord {
        final ArrayList<ReceiverRecord> ColorUtils;
        final Intent IsEnabledMessage;

        BroadcastRecord(Intent intent, ArrayList<ReceiverRecord> arrayList) {
            this.IsEnabledMessage = intent;
            this.ColorUtils = arrayList;
        }
    }

    public static LocalBroadcastManager ColorUtilsCompanion(Context context) {
        LocalBroadcastManager localBroadcastManager;
        synchronized (FlutterError) {
            if (ColorUtilsCompanion == null) {
                ColorUtilsCompanion = new LocalBroadcastManager(context.getApplicationContext());
            }
            localBroadcastManager = ColorUtilsCompanion;
        }
        return localBroadcastManager;
    }

    private LocalBroadcastManager(Context context) {
        this.ColorUtils = context;
        this.Messages_gKt = new Handler(context.getMainLooper()) { // from class: androidx.localbroadcastmanager.content.LocalBroadcastManager.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int size;
                BroadcastRecord[] broadcastRecordArr;
                if (message.what != 1) {
                    super.handleMessage(message);
                    return;
                }
                LocalBroadcastManager localBroadcastManager = LocalBroadcastManager.this;
                while (true) {
                    synchronized (localBroadcastManager.IsEnabledMessageCompanion) {
                        size = localBroadcastManager.IsEnabledMessage.size();
                        if (size <= 0) {
                            return;
                        }
                        broadcastRecordArr = new BroadcastRecord[size];
                        localBroadcastManager.IsEnabledMessage.toArray(broadcastRecordArr);
                        localBroadcastManager.IsEnabledMessage.clear();
                    }
                    for (int i = 0; i < size; i++) {
                        BroadcastRecord broadcastRecord = broadcastRecordArr[i];
                        int size2 = broadcastRecord.ColorUtils.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            ReceiverRecord receiverRecord = broadcastRecord.ColorUtils.get(i2);
                            if (!receiverRecord.IsEnabledMessageCompanion) {
                                receiverRecord.FlutterError.onReceive(localBroadcastManager.ColorUtils, broadcastRecord.IsEnabledMessage);
                            }
                        }
                    }
                }
            }
        };
    }

    public final void ColorUtils(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        synchronized (this.IsEnabledMessageCompanion) {
            ReceiverRecord receiverRecord = new ReceiverRecord(intentFilter, broadcastReceiver);
            ArrayList<ReceiverRecord> arrayList = this.IsEnabledMessageCompanion.get(broadcastReceiver);
            if (arrayList == null) {
                arrayList = new ArrayList<>(1);
                this.IsEnabledMessageCompanion.put(broadcastReceiver, arrayList);
            }
            arrayList.add(receiverRecord);
            for (int i = 0; i < intentFilter.countActions(); i++) {
                String action = intentFilter.getAction(i);
                ArrayList<ReceiverRecord> arrayList2 = this.WakelockPlusApiCompanion.get(action);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>(1);
                    this.WakelockPlusApiCompanion.put(action, arrayList2);
                }
                arrayList2.add(receiverRecord);
            }
        }
    }

    public final void FlutterError(BroadcastReceiver broadcastReceiver) {
        synchronized (this.IsEnabledMessageCompanion) {
            ArrayList<ReceiverRecord> arrayListRemove = this.IsEnabledMessageCompanion.remove(broadcastReceiver);
            if (arrayListRemove == null) {
                return;
            }
            for (int size = arrayListRemove.size() - 1; size >= 0; size--) {
                ReceiverRecord receiverRecord = arrayListRemove.get(size);
                receiverRecord.IsEnabledMessageCompanion = true;
                for (int i = 0; i < receiverRecord.IsEnabledMessage.countActions(); i++) {
                    String action = receiverRecord.IsEnabledMessage.getAction(i);
                    ArrayList<ReceiverRecord> arrayList = this.WakelockPlusApiCompanion.get(action);
                    if (arrayList != null) {
                        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                            ReceiverRecord receiverRecord2 = arrayList.get(size2);
                            if (receiverRecord2.FlutterError == broadcastReceiver) {
                                receiverRecord2.IsEnabledMessageCompanion = true;
                                arrayList.remove(size2);
                            }
                        }
                        if (arrayList.size() <= 0) {
                            this.WakelockPlusApiCompanion.remove(action);
                        }
                    }
                }
            }
        }
    }

    public final boolean ColorUtils(Intent intent) {
        int i;
        String str;
        ArrayList arrayList;
        ArrayList<ReceiverRecord> arrayList2;
        String str2;
        boolean z;
        synchronized (this.IsEnabledMessageCompanion) {
            String action = intent.getAction();
            String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.ColorUtils.getContentResolver());
            Uri data = intent.getData();
            String scheme = intent.getScheme();
            Set<String> categories = intent.getCategories();
            boolean z2 = true;
            boolean z3 = (intent.getFlags() & 8) != 0;
            ArrayList<ReceiverRecord> arrayList3 = this.WakelockPlusApiCompanion.get(intent.getAction());
            if (arrayList3 != null) {
                ArrayList arrayList4 = null;
                int i2 = 0;
                while (i2 < arrayList3.size()) {
                    ReceiverRecord receiverRecord = arrayList3.get(i2);
                    if (z3) {
                        IntentFilter intentFilter = receiverRecord.IsEnabledMessage;
                    }
                    if (receiverRecord.ColorUtils) {
                        i = i2;
                        arrayList2 = arrayList3;
                        str = action;
                        str2 = strResolveTypeIfNeeded;
                        arrayList = arrayList4;
                        z = z2;
                    } else {
                        IntentFilter intentFilter2 = receiverRecord.IsEnabledMessage;
                        String str3 = action;
                        String str4 = strResolveTypeIfNeeded;
                        i = i2;
                        str = action;
                        arrayList = arrayList4;
                        arrayList2 = arrayList3;
                        str2 = strResolveTypeIfNeeded;
                        z = z2;
                        if (intentFilter2.match(str3, str4, scheme, data, categories, "LocalBroadcastManager") >= 0) {
                            arrayList4 = arrayList == null ? new ArrayList() : arrayList;
                            arrayList4.add(receiverRecord);
                            receiverRecord.ColorUtils = z;
                        }
                        i2 = i + 1;
                        z2 = z;
                        action = str;
                        arrayList3 = arrayList2;
                        strResolveTypeIfNeeded = str2;
                    }
                    arrayList4 = arrayList;
                    i2 = i + 1;
                    z2 = z;
                    action = str;
                    arrayList3 = arrayList2;
                    strResolveTypeIfNeeded = str2;
                }
                ArrayList arrayList5 = arrayList4;
                boolean z4 = z2;
                if (arrayList5 != null) {
                    for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                        ((ReceiverRecord) arrayList5.get(i3)).ColorUtils = false;
                    }
                    this.IsEnabledMessage.add(new BroadcastRecord(intent, arrayList5));
                    if (!this.Messages_gKt.hasMessages(z4 ? 1 : 0)) {
                        this.Messages_gKt.sendEmptyMessage(z4 ? 1 : 0);
                    }
                    return z4;
                }
            }
            return false;
        }
    }
}
