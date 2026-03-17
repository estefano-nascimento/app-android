package com.microsoft.appcenter.channel;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.microsoft.appcenter.CancellationException;
import com.microsoft.appcenter.channel.Channel;
import com.microsoft.appcenter.http.HttpUtils;
import com.microsoft.appcenter.http.ServiceCallback;
import com.microsoft.appcenter.ingestion.Ingestion;
import com.microsoft.appcenter.ingestion.IngestionHttp;
import com.microsoft.appcenter.ingestion.models.Device;
import com.microsoft.appcenter.ingestion.models.Log;
import com.microsoft.appcenter.ingestion.models.LogContainer;
import com.microsoft.appcenter.ingestion.models.json.LogSerializer;
import com.microsoft.appcenter.persistence.DatabasePersistence;
import com.microsoft.appcenter.persistence.Persistence;
import com.microsoft.appcenter.utils.AppCenterLog;
import com.microsoft.appcenter.utils.HandlerUtils;
import com.microsoft.appcenter.utils.IdHelper;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes10.dex */
public class DefaultChannel implements Channel {
    private final Persistence ArtificialStackFrames;
    private final Handler ColorUtils;
    private final String ColorUtilsCompanion;
    private int FlutterError;
    private final Context IsEnabledMessage;
    private Device IsEnabledMessageCompanion;
    private final Handler Messages_gKt;
    private final Map<String, GroupState> ToggleMessage;
    private final Ingestion ToggleMessageCompanion;
    private boolean WakelockPlusApi;
    private boolean WakelockPlusApiCompanion;
    private final UUID WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final Collection<Channel.Listener> WakelockPlusApiCompanionExternalSyntheticLambda1;

    static /* synthetic */ void ColorUtilsCompanion(DefaultChannel defaultChannel, GroupState groupState, int i, String str) {
        synchronized (defaultChannel) {
            if (defaultChannel.FlutterError(groupState, i)) {
                String str2 = groupState.ColorUtils;
                defaultChannel.ArtificialStackFrames.IsEnabledMessageCompanion(str2, str);
                List<Log> listRemove = groupState.WakelockPlusApiCompanion.remove(str);
                Channel.GroupListener groupListener = groupState.IsEnabledMessage;
                if (groupListener != null) {
                    for (Log log : listRemove) {
                        groupListener.ColorUtils();
                    }
                }
                defaultChannel.IsEnabledMessageCompanion(str2);
            }
        }
    }

    static /* synthetic */ void FlutterError(DefaultChannel defaultChannel, final GroupState groupState, final int i, List list, final String str) {
        synchronized (defaultChannel) {
            if (defaultChannel.FlutterError(groupState, i)) {
                LogContainer logContainer = new LogContainer();
                logContainer.setLogs(list);
                defaultChannel.ToggleMessageCompanion.IsEnabledMessageCompanion(defaultChannel.ColorUtilsCompanion, defaultChannel.WakelockPlusApiCompanionExternalSyntheticLambda0, logContainer, new ServiceCallback() { // from class: com.microsoft.appcenter.channel.DefaultChannel.2
                    @Override // com.microsoft.appcenter.http.ServiceCallback
                    public final void FlutterError(String str2) {
                        DefaultChannel.this.ColorUtils.post(new Runnable() { // from class: com.microsoft.appcenter.channel.DefaultChannel.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                DefaultChannel.ColorUtilsCompanion(DefaultChannel.this, groupState, i, str);
                            }
                        });
                    }

                    @Override // com.microsoft.appcenter.http.ServiceCallback
                    public final void FlutterError(final Exception exc) {
                        DefaultChannel.this.ColorUtils.post(new Runnable() { // from class: com.microsoft.appcenter.channel.DefaultChannel.2.2
                            @Override // java.lang.Runnable
                            public void run() {
                                DefaultChannel.IsEnabledMessageCompanion(DefaultChannel.this, groupState, i, str, exc);
                            }
                        });
                    }
                });
                defaultChannel.ColorUtils.post(new Runnable() { // from class: com.microsoft.appcenter.channel.DefaultChannel.3
                    @Override // java.lang.Runnable
                    public void run() {
                        DefaultChannel.IsEnabledMessage(DefaultChannel.this, groupState, i);
                    }
                });
            }
        }
    }

    static /* synthetic */ void IsEnabledMessageCompanion(DefaultChannel defaultChannel, GroupState groupState, int i, String str, Exception exc) {
        synchronized (defaultChannel) {
            if (defaultChannel.FlutterError(groupState, i)) {
                String str2 = groupState.ColorUtils;
                AppCenterLog.ColorUtilsCompanion();
                List<Log> listRemove = groupState.WakelockPlusApiCompanion.remove(str);
                boolean zColorUtils = HttpUtils.ColorUtils(exc);
                if (zColorUtils) {
                    groupState.ToggleMessageCompanion += listRemove.size();
                } else {
                    Channel.GroupListener groupListener = groupState.IsEnabledMessage;
                    if (groupListener != null) {
                        for (Log log : listRemove) {
                            groupListener.ColorUtilsCompanion();
                        }
                    }
                }
                defaultChannel.ColorUtils(!zColorUtils, exc);
            }
        }
    }

    private DefaultChannel(Context context, String str, Persistence persistence, Ingestion ingestion, Handler handler) {
        this.IsEnabledMessage = context;
        this.ColorUtilsCompanion = str;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = IdHelper.ColorUtils();
        this.Messages_gKt = new Handler(Looper.getMainLooper());
        this.ToggleMessage = new HashMap();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new LinkedHashSet();
        this.ArtificialStackFrames = persistence;
        this.ToggleMessageCompanion = ingestion;
        this.ColorUtils = handler;
        this.WakelockPlusApi = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean FlutterError(com.microsoft.appcenter.channel.DefaultChannel.GroupState r2, int r3) {
        /*
            r1 = this;
            monitor-enter(r1)
            int r0 = r1.FlutterError     // Catch: java.lang.Throwable -> L14
            if (r3 != r0) goto L11
            java.util.Map<java.lang.String, com.microsoft.appcenter.channel.DefaultChannel$GroupState> r3 = r1.ToggleMessage     // Catch: java.lang.Throwable -> L14
            java.lang.String r0 = r2.ColorUtils     // Catch: java.lang.Throwable -> L14
            java.lang.Object r3 = r3.get(r0)     // Catch: java.lang.Throwable -> L14
            if (r2 != r3) goto L11
            r2 = 1
            goto L12
        L11:
            r2 = 0
        L12:
            monitor-exit(r1)
            return r2
        L14:
            r2 = move-exception
            monitor-exit(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.appcenter.channel.DefaultChannel.FlutterError(com.microsoft.appcenter.channel.DefaultChannel$GroupState, int):boolean");
    }

    @Override // com.microsoft.appcenter.channel.Channel
    public final void ColorUtilsCompanion(String str, int i, long j, int i2, Channel.GroupListener groupListener) {
        synchronized (this) {
            AppCenterLog.FlutterError();
            GroupState groupState = new GroupState(str, 50, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS, 3, groupListener);
            this.ToggleMessage.put(str, groupState);
            groupState.ToggleMessageCompanion = this.ArtificialStackFrames.ColorUtilsCompanion(str);
            IsEnabledMessageCompanion(groupState.ColorUtils);
        }
    }

    @Override // com.microsoft.appcenter.channel.Channel
    public final void FlutterError(String str) {
        synchronized (this) {
            GroupState groupStateRemove = this.ToggleMessage.remove(str);
            if (groupStateRemove != null && groupStateRemove.WakelockPlusApi) {
                groupStateRemove.WakelockPlusApi = false;
                this.Messages_gKt.removeCallbacks(groupStateRemove.Messages_gKt);
            }
        }
    }

    @Override // com.microsoft.appcenter.channel.Channel
    public final void ColorUtils(boolean z) {
        synchronized (this) {
            if (this.WakelockPlusApi == z) {
                return;
            }
            if (z) {
                this.WakelockPlusApi = true;
                this.WakelockPlusApiCompanion = false;
                this.FlutterError++;
                this.ToggleMessageCompanion.ColorUtilsCompanion();
                Iterator<String> it = this.ToggleMessage.keySet().iterator();
                while (it.hasNext()) {
                    IsEnabledMessageCompanion(it.next());
                }
            } else {
                ColorUtils(true, new CancellationException());
            }
        }
    }

    @Override // com.microsoft.appcenter.channel.Channel
    public final void ColorUtils(String str) {
        this.ToggleMessageCompanion.ColorUtilsCompanion(str);
    }

    @Override // com.microsoft.appcenter.channel.Channel
    public final void IsEnabledMessage(String str) {
        synchronized (this) {
            this.ArtificialStackFrames.FlutterError(str);
        }
    }

    private void ColorUtils(boolean z, Exception exc) {
        Channel.GroupListener groupListener;
        this.WakelockPlusApi = false;
        this.WakelockPlusApiCompanion = z;
        this.FlutterError++;
        for (GroupState groupState : this.ToggleMessage.values()) {
            if (groupState.WakelockPlusApi) {
                groupState.WakelockPlusApi = false;
                this.Messages_gKt.removeCallbacks(groupState.Messages_gKt);
            }
            Iterator<Map.Entry<String, List<Log>>> it = groupState.WakelockPlusApiCompanion.entrySet().iterator();
            while (it.hasNext()) {
                List<Log> list = groupState.WakelockPlusApiCompanion.get(it.next().getKey());
                it.remove();
                if (z && (groupListener = groupState.IsEnabledMessage) != null) {
                    for (Log log : list) {
                        groupListener.ColorUtilsCompanion();
                    }
                }
            }
        }
        try {
            this.ToggleMessageCompanion.close();
        } catch (IOException unused) {
            AppCenterLog.ColorUtilsCompanion();
        }
        if (z) {
            Iterator<GroupState> it2 = this.ToggleMessage.values().iterator();
            while (it2.hasNext()) {
                ColorUtilsCompanion(it2.next());
            }
            return;
        }
        this.ArtificialStackFrames.ColorUtils();
    }

    private void ColorUtilsCompanion(GroupState groupState) {
        do {
            ArrayList<Log> arrayList = new ArrayList();
            this.ArtificialStackFrames.IsEnabledMessageCompanion(groupState.ColorUtils, 100, arrayList);
            if (arrayList.size() > 0 && groupState.IsEnabledMessage != null) {
                for (Log log : arrayList) {
                    groupState.IsEnabledMessage.IsEnabledMessage();
                    Channel.GroupListener groupListener = groupState.IsEnabledMessage;
                    new CancellationException();
                    groupListener.ColorUtilsCompanion();
                }
            }
            if (arrayList.size() < 100) {
                break;
            }
        } while (groupState.IsEnabledMessage != null);
        this.ArtificialStackFrames.FlutterError(groupState.ColorUtils);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ColorUtilsCompanion(String str) {
        synchronized (this) {
            if (this.WakelockPlusApi) {
                final GroupState groupState = this.ToggleMessage.get(str);
                int iMin = Math.min(groupState.ToggleMessageCompanion, groupState.FlutterError);
                AppCenterLog.FlutterError();
                if (groupState.WakelockPlusApi) {
                    groupState.WakelockPlusApi = false;
                    this.Messages_gKt.removeCallbacks(groupState.Messages_gKt);
                }
                if (groupState.WakelockPlusApiCompanion.size() == groupState.ColorUtilsCompanion) {
                    int i = groupState.ColorUtilsCompanion;
                    AppCenterLog.FlutterError();
                    return;
                }
                final ArrayList<Log> arrayList = new ArrayList(iMin);
                final int i2 = this.FlutterError;
                final String strIsEnabledMessageCompanion = this.ArtificialStackFrames.IsEnabledMessageCompanion(str, iMin, arrayList);
                groupState.ToggleMessageCompanion -= iMin;
                if (strIsEnabledMessageCompanion == null) {
                    return;
                }
                String str2 = groupState.ColorUtils;
                int i3 = groupState.ToggleMessageCompanion;
                AppCenterLog.FlutterError();
                if (groupState.IsEnabledMessage != null) {
                    for (Log log : arrayList) {
                        groupState.IsEnabledMessage.IsEnabledMessage();
                    }
                }
                groupState.WakelockPlusApiCompanion.put(strIsEnabledMessageCompanion, arrayList);
                HandlerUtils.ColorUtils(new Runnable() { // from class: com.microsoft.appcenter.channel.DefaultChannel.1
                    @Override // java.lang.Runnable
                    public void run() {
                        DefaultChannel.FlutterError(DefaultChannel.this, groupState, i2, arrayList, strIsEnabledMessageCompanion);
                    }
                });
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0065 A[Catch: all -> 0x00a5, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x000b, B:8:0x0010, B:10:0x0014, B:12:0x001b, B:15:0x002c, B:16:0x0032, B:18:0x0038, B:19:0x0042, B:21:0x0048, B:23:0x004c, B:28:0x005a, B:25:0x0055, B:29:0x005f, B:31:0x0065, B:32:0x006d, B:33:0x0073, B:35:0x0079, B:37:0x0080, B:39:0x0096, B:40:0x009c, B:42:0x00a0), top: B:51:0x0001, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0079 A[Catch: all -> 0x00a5, LOOP:1: B:33:0x0073->B:35:0x0079, LOOP_END, TRY_LEAVE, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x000b, B:8:0x0010, B:10:0x0014, B:12:0x001b, B:15:0x002c, B:16:0x0032, B:18:0x0038, B:19:0x0042, B:21:0x0048, B:23:0x004c, B:28:0x005a, B:25:0x0055, B:29:0x005f, B:31:0x0065, B:32:0x006d, B:33:0x0073, B:35:0x0079, B:37:0x0080, B:39:0x0096, B:40:0x009c, B:42:0x00a0), top: B:51:0x0001, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0096 A[Catch: PersistenceException -> 0x00a0, all -> 0x00a5, TryCatch #0 {PersistenceException -> 0x00a0, blocks: (B:37:0x0080, B:39:0x0096, B:40:0x009c), top: B:49:0x0080, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009c A[Catch: PersistenceException -> 0x00a0, all -> 0x00a5, TRY_LEAVE, TryCatch #0 {PersistenceException -> 0x00a0, blocks: (B:37:0x0080, B:39:0x0096, B:40:0x009c), top: B:49:0x0080, outer: #1 }] */
    @Override // com.microsoft.appcenter.channel.Channel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtilsCompanion(com.microsoft.appcenter.ingestion.models.Log r4, java.lang.String r5) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.util.Map<java.lang.String, com.microsoft.appcenter.channel.DefaultChannel$GroupState> r0 = r3.ToggleMessage     // Catch: java.lang.Throwable -> La5
            java.lang.Object r0 = r0.get(r5)     // Catch: java.lang.Throwable -> La5
            com.microsoft.appcenter.channel.DefaultChannel$GroupState r0 = (com.microsoft.appcenter.channel.DefaultChannel.GroupState) r0     // Catch: java.lang.Throwable -> La5
            if (r0 != 0) goto L10
            com.microsoft.appcenter.utils.AppCenterLog.IsEnabledMessageCompanion()     // Catch: java.lang.Throwable -> La5
            monitor-exit(r3)
            return
        L10:
            boolean r1 = r3.WakelockPlusApiCompanion     // Catch: java.lang.Throwable -> La5
            if (r1 == 0) goto L2c
            com.microsoft.appcenter.utils.AppCenterLog.ToggleMessage()     // Catch: java.lang.Throwable -> La5
            com.microsoft.appcenter.channel.Channel$GroupListener r4 = r0.IsEnabledMessage     // Catch: java.lang.Throwable -> La5
            if (r4 == 0) goto L2a
            com.microsoft.appcenter.channel.Channel$GroupListener r4 = r0.IsEnabledMessage     // Catch: java.lang.Throwable -> La5
            r4.IsEnabledMessage()     // Catch: java.lang.Throwable -> La5
            com.microsoft.appcenter.channel.Channel$GroupListener r4 = r0.IsEnabledMessage     // Catch: java.lang.Throwable -> La5
            com.microsoft.appcenter.CancellationException r5 = new com.microsoft.appcenter.CancellationException     // Catch: java.lang.Throwable -> La5
            r5.<init>()     // Catch: java.lang.Throwable -> La5
            r4.ColorUtilsCompanion()     // Catch: java.lang.Throwable -> La5
        L2a:
            monitor-exit(r3)
            return
        L2c:
            java.util.Collection<com.microsoft.appcenter.channel.Channel$Listener> r1 = r3.WakelockPlusApiCompanionExternalSyntheticLambda1     // Catch: java.lang.Throwable -> La5
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> La5
        L32:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> La5
            if (r2 == 0) goto L42
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> La5
            com.microsoft.appcenter.channel.Channel$Listener r2 = (com.microsoft.appcenter.channel.Channel.Listener) r2     // Catch: java.lang.Throwable -> La5
            r2.ColorUtilsCompanion(r4)     // Catch: java.lang.Throwable -> La5
            goto L32
        L42:
            com.microsoft.appcenter.ingestion.models.Device r1 = r4.getDevice()     // Catch: java.lang.Throwable -> La5
            if (r1 != 0) goto L5f
            com.microsoft.appcenter.ingestion.models.Device r1 = r3.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> La5
            if (r1 != 0) goto L5a
            android.content.Context r1 = r3.IsEnabledMessage     // Catch: com.microsoft.appcenter.utils.DeviceInfoHelper.DeviceInfoException -> L55 java.lang.Throwable -> La5
            com.microsoft.appcenter.ingestion.models.Device r1 = com.microsoft.appcenter.utils.DeviceInfoHelper.ColorUtilsCompanion(r1)     // Catch: com.microsoft.appcenter.utils.DeviceInfoHelper.DeviceInfoException -> L55 java.lang.Throwable -> La5
            r3.IsEnabledMessageCompanion = r1     // Catch: com.microsoft.appcenter.utils.DeviceInfoHelper.DeviceInfoException -> L55 java.lang.Throwable -> La5
            goto L5a
        L55:
            com.microsoft.appcenter.utils.AppCenterLog.ColorUtilsCompanion()     // Catch: java.lang.Throwable -> La5
            monitor-exit(r3)
            return
        L5a:
            com.microsoft.appcenter.ingestion.models.Device r1 = r3.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> La5
            r4.setDevice(r1)     // Catch: java.lang.Throwable -> La5
        L5f:
            java.util.Date r1 = r4.getTimestamp()     // Catch: java.lang.Throwable -> La5
            if (r1 != 0) goto L6d
            java.util.Date r1 = new java.util.Date     // Catch: java.lang.Throwable -> La5
            r1.<init>()     // Catch: java.lang.Throwable -> La5
            r4.setTimestamp(r1)     // Catch: java.lang.Throwable -> La5
        L6d:
            java.util.Collection<com.microsoft.appcenter.channel.Channel$Listener> r1 = r3.WakelockPlusApiCompanionExternalSyntheticLambda1     // Catch: java.lang.Throwable -> La5
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> La5
        L73:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> La5
            if (r2 == 0) goto L80
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> La5
            com.microsoft.appcenter.channel.Channel$Listener r2 = (com.microsoft.appcenter.channel.Channel.Listener) r2     // Catch: java.lang.Throwable -> La5
            goto L73
        L80:
            com.microsoft.appcenter.persistence.Persistence r1 = r3.ArtificialStackFrames     // Catch: com.microsoft.appcenter.persistence.Persistence.PersistenceException -> La0 java.lang.Throwable -> La5
            r1.ColorUtils(r5, r4)     // Catch: com.microsoft.appcenter.persistence.Persistence.PersistenceException -> La0 java.lang.Throwable -> La5
            int r4 = r0.ToggleMessageCompanion     // Catch: com.microsoft.appcenter.persistence.Persistence.PersistenceException -> La0 java.lang.Throwable -> La5
            int r4 = r4 + 1
            r0.ToggleMessageCompanion = r4     // Catch: com.microsoft.appcenter.persistence.Persistence.PersistenceException -> La0 java.lang.Throwable -> La5
            java.lang.String r4 = r0.ColorUtils     // Catch: com.microsoft.appcenter.persistence.Persistence.PersistenceException -> La0 java.lang.Throwable -> La5
            int r4 = r0.ToggleMessageCompanion     // Catch: com.microsoft.appcenter.persistence.Persistence.PersistenceException -> La0 java.lang.Throwable -> La5
            com.microsoft.appcenter.utils.AppCenterLog.FlutterError()     // Catch: com.microsoft.appcenter.persistence.Persistence.PersistenceException -> La0 java.lang.Throwable -> La5
            boolean r4 = r3.WakelockPlusApi     // Catch: com.microsoft.appcenter.persistence.Persistence.PersistenceException -> La0 java.lang.Throwable -> La5
            if (r4 == 0) goto L9c
            java.lang.String r4 = r0.ColorUtils     // Catch: com.microsoft.appcenter.persistence.Persistence.PersistenceException -> La0 java.lang.Throwable -> La5
            r3.IsEnabledMessageCompanion(r4)     // Catch: com.microsoft.appcenter.persistence.Persistence.PersistenceException -> La0 java.lang.Throwable -> La5
            goto La3
        L9c:
            com.microsoft.appcenter.utils.AppCenterLog.ToggleMessage()     // Catch: com.microsoft.appcenter.persistence.Persistence.PersistenceException -> La0 java.lang.Throwable -> La5
            goto La3
        La0:
            com.microsoft.appcenter.utils.AppCenterLog.IsEnabledMessageCompanion()     // Catch: java.lang.Throwable -> La5
        La3:
            monitor-exit(r3)
            return
        La5:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.appcenter.channel.DefaultChannel.ColorUtilsCompanion(com.microsoft.appcenter.ingestion.models.Log, java.lang.String):void");
    }

    private void IsEnabledMessageCompanion(String str) {
        synchronized (this) {
            GroupState groupState = this.ToggleMessage.get(str);
            long j = groupState.ToggleMessageCompanion;
            AppCenterLog.FlutterError();
            if (j >= groupState.FlutterError) {
                ColorUtilsCompanion(str);
            } else if (j > 0 && !groupState.WakelockPlusApi) {
                groupState.WakelockPlusApi = true;
                this.Messages_gKt.postDelayed(groupState.Messages_gKt, groupState.IsEnabledMessageCompanion);
            }
        }
    }

    @Override // com.microsoft.appcenter.channel.Channel
    public final void ColorUtilsCompanion(Channel.Listener listener) {
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.add(listener);
        }
    }

    @Override // com.microsoft.appcenter.channel.Channel
    public final void IsEnabledMessageCompanion(Channel.Listener listener) {
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.remove(listener);
        }
    }

    @Override // com.microsoft.appcenter.channel.Channel
    public final void IsEnabledMessageCompanion() {
        synchronized (this) {
            ColorUtils(false, new CancellationException());
        }
    }

    class GroupState {
        final String ColorUtils;
        final int ColorUtilsCompanion;
        final int FlutterError;
        final Channel.GroupListener IsEnabledMessage;
        final long IsEnabledMessageCompanion;
        int ToggleMessageCompanion;
        boolean WakelockPlusApi;
        final Map<String, List<Log>> WakelockPlusApiCompanion = new HashMap();
        final Runnable Messages_gKt = new Runnable() { // from class: com.microsoft.appcenter.channel.DefaultChannel.GroupState.1
            @Override // java.lang.Runnable
            public void run() {
                GroupState.this.WakelockPlusApi = false;
                DefaultChannel.this.ColorUtils.post(new Runnable() { // from class: com.microsoft.appcenter.channel.DefaultChannel.GroupState.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        DefaultChannel.this.ColorUtilsCompanion(GroupState.this.ColorUtils);
                    }
                });
            }
        };

        GroupState(String str, int i, long j, int i2, Channel.GroupListener groupListener) {
            this.ColorUtils = str;
            this.FlutterError = i;
            this.IsEnabledMessageCompanion = j;
            this.ColorUtilsCompanion = i2;
            this.IsEnabledMessage = groupListener;
        }
    }

    public DefaultChannel(Context context, String str, LogSerializer logSerializer, Handler handler) {
        DatabasePersistence databasePersistence = new DatabasePersistence();
        databasePersistence.ColorUtils = logSerializer;
        this(context, str, databasePersistence, new IngestionHttp(context, logSerializer), handler);
    }

    static /* synthetic */ void IsEnabledMessage(DefaultChannel defaultChannel, GroupState groupState, int i) {
        if (defaultChannel.FlutterError(groupState, i)) {
            defaultChannel.IsEnabledMessageCompanion(groupState.ColorUtils);
        }
    }
}
