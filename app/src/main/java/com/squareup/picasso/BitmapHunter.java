package com.squareup.picasso;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import com.squareup.picasso.NetworkRequestHandler;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestHandler;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
class BitmapHunter implements Runnable {
    final int ArtificialStackFrames;
    final Dispatcher ColorUtils;
    final Cache ColorUtilsCompanion;
    final Stats CoroutineDebuggingKt;
    List<Action> FlutterError;
    final int ICustomTabsCallback = ICustomTabsService.incrementAndGet();
    int ICustomTabsCallbackDefault;
    Action IsEnabledMessage;
    final Request IsEnabledMessageCompanion;
    Exception Messages_gKt;
    Picasso.LoadedFrom ToggleMessage;
    Future<?> ToggleMessageCompanion;
    int WakelockPlusApi;
    Picasso.Priority WakelockPlusApiCodec;
    final String WakelockPlusApiCompanion;
    final RequestHandler WakelockPlusApiCompanionExternalSyntheticLambda0;
    int WakelockPlusApiCompanionExternalSyntheticLambda1;
    final Picasso WakelockPlusApiCompanioncodec2;
    Bitmap _CREATION;
    private static final Object _BOUNDARY = new Object();
    private static final ThreadLocal<StringBuilder> ICustomTabsCallbackStub = new ThreadLocal<StringBuilder>() { // from class: com.squareup.picasso.BitmapHunter.1
        AnonymousClass1() {
        }

        @Override // java.lang.ThreadLocal
        protected final /* synthetic */ StringBuilder initialValue() {
            return new StringBuilder("Picasso-");
        }
    };
    private static final AtomicInteger ICustomTabsService = new AtomicInteger();
    private static final RequestHandler ICustomTabsCallback_Parcel = new RequestHandler() { // from class: com.squareup.picasso.BitmapHunter.2
        @Override // com.squareup.picasso.RequestHandler
        public final boolean ColorUtilsCompanion(Request request) {
            return true;
        }

        AnonymousClass2() {
        }

        @Override // com.squareup.picasso.RequestHandler
        public final RequestHandler.Result IsEnabledMessageCompanion(Request request, int i) throws IOException {
            StringBuilder sb = new StringBuilder("Unrecognized type of request: ");
            sb.append(request);
            throw new IllegalStateException(sb.toString());
        }
    };

    private static boolean IsEnabledMessage(boolean z, int i, int i2, int i3, int i4) {
        return !z || (i3 != 0 && i > i3) || (i4 != 0 && i2 > i4);
    }

    /* JADX INFO: renamed from: com.squareup.picasso.BitmapHunter$1 */
    static final class AnonymousClass1 extends ThreadLocal<StringBuilder> {
        AnonymousClass1() {
        }

        @Override // java.lang.ThreadLocal
        protected final /* synthetic */ StringBuilder initialValue() {
            return new StringBuilder("Picasso-");
        }
    }

    /* JADX INFO: renamed from: com.squareup.picasso.BitmapHunter$2 */
    static final class AnonymousClass2 extends RequestHandler {
        @Override // com.squareup.picasso.RequestHandler
        public final boolean ColorUtilsCompanion(Request request) {
            return true;
        }

        AnonymousClass2() {
        }

        @Override // com.squareup.picasso.RequestHandler
        public final RequestHandler.Result IsEnabledMessageCompanion(Request request, int i) throws IOException {
            StringBuilder sb = new StringBuilder("Unrecognized type of request: ");
            sb.append(request);
            throw new IllegalStateException(sb.toString());
        }
    }

    private BitmapHunter(Picasso picasso, Dispatcher dispatcher, Cache cache, Stats stats, Action action, RequestHandler requestHandler) {
        this.WakelockPlusApiCompanioncodec2 = picasso;
        this.ColorUtils = dispatcher;
        this.ColorUtilsCompanion = cache;
        this.CoroutineDebuggingKt = stats;
        this.IsEnabledMessage = action;
        this.WakelockPlusApiCompanion = action.IsEnabledMessage;
        this.IsEnabledMessageCompanion = action.WakelockPlusApiCompanion;
        this.WakelockPlusApiCodec = action.WakelockPlusApiCompanion.WakelockPlusApi;
        this.ArtificialStackFrames = action.FlutterError;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = action.ToggleMessage;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = requestHandler;
        this.ICustomTabsCallbackDefault = requestHandler.IsEnabledMessage();
    }

    /* JADX WARN: Removed duplicated region for block: B:330:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x03bc A[Catch: all -> 0x0412, TRY_LEAVE, TryCatch #2 {all -> 0x0412, blocks: (B:397:0x03b0, B:399:0x03bc, B:302:0x019b, B:310:0x02a0, B:326:0x02bf, B:332:0x02d1, B:333:0x02d7, B:336:0x02df, B:339:0x02ec, B:341:0x02f1, B:343:0x02f6, B:350:0x0316, B:362:0x0355, B:364:0x035b, B:346:0x0308, B:348:0x030f, B:349:0x0312, B:353:0x0325, B:360:0x0342, B:356:0x0336, B:358:0x033b, B:359:0x033e, B:340:0x02ef, B:337:0x02e5, B:366:0x0363, B:369:0x036d, B:371:0x0372, B:373:0x0375, B:375:0x037a, B:379:0x0381, B:381:0x0387, B:374:0x0378, B:370:0x0370, B:387:0x0395, B:389:0x039a, B:391:0x039d, B:393:0x03a2, B:395:0x03a9, B:392:0x03a0, B:388:0x0398, B:303:0x020d), top: B:428:0x0136 }] */
    /* JADX WARN: Removed duplicated region for block: B:401:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x03cb A[Catch: all -> 0x0410, TryCatch #0 {all -> 0x0410, blocks: (B:405:0x03d8, B:407:0x03de, B:409:0x03ec, B:402:0x03c5, B:404:0x03cb), top: B:425:0x03c5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.graphics.Bitmap ColorUtils() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1072
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.picasso.BitmapHunter.ColorUtils():android.graphics.Bitmap");
    }

    final void FlutterError(Action action) {
        boolean z = this.WakelockPlusApiCompanioncodec2.WakelockPlusApi;
        Request request = action.WakelockPlusApiCompanion;
        if (this.IsEnabledMessage == null) {
            this.IsEnabledMessage = action;
            if (z) {
                List<Action> list = this.FlutterError;
                if (list == null || list.isEmpty()) {
                    Utils.IsEnabledMessageCompanion("Hunter", "joined", request.IsEnabledMessage(), "to empty hunter");
                    return;
                } else {
                    Utils.IsEnabledMessageCompanion("Hunter", "joined", request.IsEnabledMessage(), Utils.IsEnabledMessage(this, "to "));
                    return;
                }
            }
            return;
        }
        if (this.FlutterError == null) {
            this.FlutterError = new ArrayList(3);
        }
        this.FlutterError.add(action);
        if (z) {
            Utils.IsEnabledMessageCompanion("Hunter", "joined", request.IsEnabledMessage(), Utils.IsEnabledMessage(this, "to "));
        }
        Picasso.Priority priority = action.WakelockPlusApiCompanion.WakelockPlusApi;
        if (priority.ordinal() > this.WakelockPlusApiCodec.ordinal()) {
            this.WakelockPlusApiCodec = priority;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void ColorUtils(com.squareup.picasso.Action r7) {
        /*
            r6 = this;
            com.squareup.picasso.Action r0 = r6.IsEnabledMessage
            if (r0 != r7) goto L8
            r0 = 0
            r6.IsEnabledMessage = r0
            goto L12
        L8:
            java.util.List<com.squareup.picasso.Action> r0 = r6.FlutterError
            if (r0 == 0) goto L5d
            boolean r0 = r0.remove(r7)
            if (r0 == 0) goto L5d
        L12:
            com.squareup.picasso.Request r0 = r7.WakelockPlusApiCompanion
            com.squareup.picasso.Picasso$Priority r0 = r0.WakelockPlusApi
            com.squareup.picasso.Picasso$Priority r1 = r6.WakelockPlusApiCodec
            if (r0 != r1) goto L5d
            com.squareup.picasso.Picasso$Priority r0 = com.squareup.picasso.Picasso.Priority.LOW
            java.util.List<com.squareup.picasso.Action> r1 = r6.FlutterError
            r2 = 0
            if (r1 == 0) goto L29
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L29
            r1 = 1
            goto L2a
        L29:
            r1 = r2
        L2a:
            com.squareup.picasso.Action r3 = r6.IsEnabledMessage
            if (r3 != 0) goto L31
            if (r1 != 0) goto L31
            goto L5b
        L31:
            if (r3 == 0) goto L37
            com.squareup.picasso.Request r0 = r3.WakelockPlusApiCompanion
            com.squareup.picasso.Picasso$Priority r0 = r0.WakelockPlusApi
        L37:
            if (r1 == 0) goto L5b
            java.util.List<com.squareup.picasso.Action> r1 = r6.FlutterError
            int r1 = r1.size()
        L3f:
            if (r2 >= r1) goto L5b
            java.util.List<com.squareup.picasso.Action> r3 = r6.FlutterError
            java.lang.Object r3 = r3.get(r2)
            com.squareup.picasso.Action r3 = (com.squareup.picasso.Action) r3
            com.squareup.picasso.Request r3 = r3.WakelockPlusApiCompanion
            com.squareup.picasso.Picasso$Priority r3 = r3.WakelockPlusApi
            int r4 = r3.ordinal()
            int r5 = r0.ordinal()
            if (r4 <= r5) goto L58
            r0 = r3
        L58:
            int r2 = r2 + 1
            goto L3f
        L5b:
            r6.WakelockPlusApiCodec = r0
        L5d:
            com.squareup.picasso.Picasso r0 = r6.WakelockPlusApiCompanioncodec2
            boolean r0 = r0.WakelockPlusApi
            if (r0 == 0) goto L76
            com.squareup.picasso.Request r7 = r7.WakelockPlusApiCompanion
            java.lang.String r7 = r7.IsEnabledMessage()
            java.lang.String r0 = "from "
            java.lang.String r0 = com.squareup.picasso.Utils.IsEnabledMessage(r6, r0)
            java.lang.String r1 = "Hunter"
            java.lang.String r2 = "removed"
            com.squareup.picasso.Utils.IsEnabledMessageCompanion(r1, r2, r7, r0)
        L76:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.picasso.BitmapHunter.ColorUtils(com.squareup.picasso.Action):void");
    }

    final boolean FlutterError() {
        Future<?> future;
        if (this.IsEnabledMessage != null) {
            return false;
        }
        List<Action> list = this.FlutterError;
        return (list == null || list.isEmpty()) && (future = this.ToggleMessageCompanion) != null && future.cancel(false);
    }

    private static Bitmap ColorUtils(List<Transformation> list, Bitmap bitmap) {
        int size = list.size();
        int i = 0;
        while (i < size) {
            Transformation transformation = list.get(i);
            try {
                Bitmap bitmapColorUtils = transformation.ColorUtils(bitmap);
                if (bitmapColorUtils == null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Transformation ");
                    sb.append(transformation.ColorUtilsCompanion());
                    sb.append(" returned null after ");
                    sb.append(i);
                    sb.append(" previous transformation(s).\n\nTransformation list:\n");
                    Iterator<Transformation> it = list.iterator();
                    while (it.hasNext()) {
                        sb.append(it.next().ColorUtilsCompanion());
                        sb.append('\n');
                    }
                    Picasso.IsEnabledMessage.post(new Runnable() { // from class: com.squareup.picasso.BitmapHunter.4
                        final /* synthetic */ StringBuilder IsEnabledMessageCompanion;

                        AnonymousClass4(StringBuilder sb2) {
                            sb = sb2;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            throw new NullPointerException(sb.toString());
                        }
                    });
                    return null;
                }
                if (bitmapColorUtils == bitmap && bitmap.isRecycled()) {
                    Picasso.IsEnabledMessage.post(new Runnable() { // from class: com.squareup.picasso.BitmapHunter.5
                        AnonymousClass5() {
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            StringBuilder sb2 = new StringBuilder("Transformation ");
                            sb2.append(transformation.ColorUtilsCompanion());
                            sb2.append(" returned input Bitmap but recycled it.");
                            throw new IllegalStateException(sb2.toString());
                        }
                    });
                    return null;
                }
                if (bitmapColorUtils != bitmap && !bitmap.isRecycled()) {
                    Picasso.IsEnabledMessage.post(new Runnable() { // from class: com.squareup.picasso.BitmapHunter.6
                        AnonymousClass6() {
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            StringBuilder sb2 = new StringBuilder("Transformation ");
                            sb2.append(transformation.ColorUtilsCompanion());
                            sb2.append(" mutated input Bitmap but failed to recycle the original.");
                            throw new IllegalStateException(sb2.toString());
                        }
                    });
                    return null;
                }
                i++;
                bitmap = bitmapColorUtils;
            } catch (RuntimeException e) {
                Picasso.IsEnabledMessage.post(new Runnable() { // from class: com.squareup.picasso.BitmapHunter.3
                    final /* synthetic */ RuntimeException IsEnabledMessage;

                    AnonymousClass3(RuntimeException e2) {
                        runtimeException = e2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        StringBuilder sb2 = new StringBuilder("Transformation ");
                        sb2.append(transformation.ColorUtilsCompanion());
                        sb2.append(" crashed with exception.");
                        throw new RuntimeException(sb2.toString(), runtimeException);
                    }
                });
                return null;
            }
        }
        return bitmap;
    }

    /* JADX INFO: renamed from: com.squareup.picasso.BitmapHunter$3 */
    static final class AnonymousClass3 implements Runnable {
        final /* synthetic */ RuntimeException IsEnabledMessage;

        AnonymousClass3(RuntimeException e2) {
            runtimeException = e2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            StringBuilder sb2 = new StringBuilder("Transformation ");
            sb2.append(transformation.ColorUtilsCompanion());
            sb2.append(" crashed with exception.");
            throw new RuntimeException(sb2.toString(), runtimeException);
        }
    }

    /* JADX INFO: renamed from: com.squareup.picasso.BitmapHunter$4 */
    static final class AnonymousClass4 implements Runnable {
        final /* synthetic */ StringBuilder IsEnabledMessageCompanion;

        AnonymousClass4(StringBuilder sb2) {
            sb = sb2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            throw new NullPointerException(sb.toString());
        }
    }

    /* JADX INFO: renamed from: com.squareup.picasso.BitmapHunter$5 */
    static final class AnonymousClass5 implements Runnable {
        AnonymousClass5() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            StringBuilder sb2 = new StringBuilder("Transformation ");
            sb2.append(transformation.ColorUtilsCompanion());
            sb2.append(" returned input Bitmap but recycled it.");
            throw new IllegalStateException(sb2.toString());
        }
    }

    /* JADX INFO: renamed from: com.squareup.picasso.BitmapHunter$6 */
    static final class AnonymousClass6 implements Runnable {
        AnonymousClass6() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            StringBuilder sb2 = new StringBuilder("Transformation ");
            sb2.append(transformation.ColorUtilsCompanion());
            sb2.append(" mutated input Bitmap but failed to recycle the original.");
            throw new IllegalStateException(sb2.toString());
        }
    }

    static BitmapHunter ColorUtils(Picasso picasso, Dispatcher dispatcher, Cache cache, Stats stats, Action action) {
        Request request = action.WakelockPlusApiCompanion;
        List<RequestHandler> list = picasso.WakelockPlusApiCodec;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            RequestHandler requestHandler = list.get(i);
            if (requestHandler.ColorUtilsCompanion(request)) {
                return new BitmapHunter(picasso, dispatcher, cache, stats, action, requestHandler);
            }
        }
        return new BitmapHunter(picasso, dispatcher, cache, stats, action, ICustomTabsCallback_Parcel);
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        String str;
        String hexString;
        String str2 = "Picasso-Idle";
        try {
        } catch (Throwable th) {
            th = th;
        }
        try {
            try {
                try {
                    try {
                        Request request = this.IsEnabledMessageCompanion;
                        Uri uri = request.ICustomTabsCallbackDefault;
                        if (uri != null) {
                            hexString = String.valueOf(uri.getPath());
                        } else {
                            hexString = Integer.toHexString(request.WakelockPlusApiCodec);
                        }
                        StringBuilder sb = ICustomTabsCallbackStub.get();
                        sb.ensureCapacity(hexString.length() + 8);
                        sb.replace(8, sb.length(), hexString);
                        Thread.currentThread().setName(sb.toString());
                        if (this.WakelockPlusApiCompanioncodec2.WakelockPlusApi) {
                            Utils.ColorUtils("Hunter", "executing", Utils.IsEnabledMessageCompanion(this));
                        }
                        Bitmap bitmapColorUtils = ColorUtils();
                        this._CREATION = bitmapColorUtils;
                        if (bitmapColorUtils == null) {
                            Handler handler = this.ColorUtils.ToggleMessageCompanion;
                            handler.sendMessage(handler.obtainMessage(6, this));
                        } else {
                            Handler handler2 = this.ColorUtils.ToggleMessageCompanion;
                            handler2.sendMessage(handler2.obtainMessage(4, this));
                        }
                    } catch (IOException e) {
                        str = "Picasso-Idle";
                        this.Messages_gKt = e;
                        Handler handler3 = this.ColorUtils.ToggleMessageCompanion;
                        handler3.sendMessageDelayed(handler3.obtainMessage(5, this), 500L);
                    } catch (OutOfMemoryError e2) {
                        try {
                            StringWriter stringWriter = new StringWriter();
                            Stats stats = this.CoroutineDebuggingKt;
                            str = "Picasso-Idle";
                            try {
                                StatsSnapshot statsSnapshot = new StatsSnapshot(stats.ColorUtilsCompanion.IsEnabledMessageCompanion(), stats.ColorUtilsCompanion.FlutterError(), stats.IsEnabledMessageCompanion, stats.Messages_gKt, stats.WakelockPlusApiCodec, stats.WakelockPlusApiCompanionExternalSyntheticLambda1, stats.ArtificialStackFrames, stats.FlutterError, stats.ColorUtils, stats.IsEnabledMessage, stats.ToggleMessageCompanion, stats.WakelockPlusApiCompanion, stats.WakelockPlusApiCompanionExternalSyntheticLambda0, System.currentTimeMillis());
                                PrintWriter printWriter = new PrintWriter(stringWriter);
                                printWriter.println("===============BEGIN PICASSO STATS ===============");
                                printWriter.println("Memory Cache Stats");
                                printWriter.print("  Max Cache Size: ");
                                printWriter.println(statsSnapshot.ToggleMessageCompanion);
                                printWriter.print("  Cache Size: ");
                                printWriter.println(statsSnapshot.ToggleMessage);
                                printWriter.print("  Cache % Full: ");
                                printWriter.println((int) Math.ceil((statsSnapshot.ToggleMessage / statsSnapshot.ToggleMessageCompanion) * 100.0f));
                                printWriter.print("  Cache Hits: ");
                                printWriter.println(statsSnapshot.IsEnabledMessageCompanion);
                                printWriter.print("  Cache Misses: ");
                                printWriter.println(statsSnapshot.ColorUtilsCompanion);
                                printWriter.println("Network Stats");
                                printWriter.print("  Download Count: ");
                                printWriter.println(statsSnapshot.WakelockPlusApi);
                                printWriter.print("  Total Download Size: ");
                                printWriter.println(statsSnapshot.WakelockPlusApiCodec);
                                printWriter.print("  Average Download Size: ");
                                printWriter.println(statsSnapshot.FlutterError);
                                printWriter.println("Bitmap Stats");
                                printWriter.print("  Total Bitmaps Decoded: ");
                                printWriter.println(statsSnapshot.Messages_gKt);
                                printWriter.print("  Total Bitmap Size: ");
                                printWriter.println(statsSnapshot.WakelockPlusApiCompanionExternalSyntheticLambda0);
                                printWriter.print("  Total Transformed Bitmaps: ");
                                printWriter.println(statsSnapshot.WakelockPlusApiCompanionExternalSyntheticLambda1);
                                printWriter.print("  Total Transformed Bitmap Size: ");
                                printWriter.println(statsSnapshot.ArtificialStackFrames);
                                printWriter.print("  Average Bitmap Size: ");
                                printWriter.println(statsSnapshot.ColorUtils);
                                printWriter.print("  Average Transformed Bitmap Size: ");
                                printWriter.println(statsSnapshot.IsEnabledMessage);
                                printWriter.println("===============END PICASSO STATS ===============");
                                printWriter.flush();
                                this.Messages_gKt = new RuntimeException(stringWriter.toString(), e2);
                                Handler handler4 = this.ColorUtils.ToggleMessageCompanion;
                                handler4.sendMessage(handler4.obtainMessage(6, this));
                            } catch (Throwable th2) {
                                th = th2;
                                str2 = str;
                                Thread.currentThread().setName(str2);
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            Thread.currentThread().setName(str2);
                            throw th;
                        }
                    }
                } catch (Exception e3) {
                    this.Messages_gKt = e3;
                    Handler handler5 = this.ColorUtils.ToggleMessageCompanion;
                    handler5.sendMessage(handler5.obtainMessage(6, this));
                }
                str = "Picasso-Idle";
            } catch (NetworkRequestHandler.ResponseException e4) {
                str = "Picasso-Idle";
                if (!NetworkPolicy.IsEnabledMessageCompanion(e4.IsEnabledMessageCompanion) || e4.ColorUtils != 504) {
                    this.Messages_gKt = e4;
                }
                Handler handler6 = this.ColorUtils.ToggleMessageCompanion;
                handler6.sendMessage(handler6.obtainMessage(6, this));
            }
            Thread.currentThread().setName(str);
        } catch (Throwable th4) {
            th = th4;
            Thread.currentThread().setName(str2);
            throw th;
        }
    }
}
