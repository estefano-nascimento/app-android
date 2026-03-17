package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.Metrics;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure;
import androidx.constraintlayout.solver.widgets.analyzer.ChainRun;
import androidx.constraintlayout.solver.widgets.analyzer.DependencyGraph;
import androidx.constraintlayout.solver.widgets.analyzer.DimensionDependency;
import androidx.constraintlayout.solver.widgets.analyzer.WidgetRun;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintWidgetContainer extends WidgetContainer {
    int MediaBrowserCompatSearchCallback;
    int MediaBrowserCompatSearchResultReceiver;
    public Metrics MediaBrowserCompatServiceBinderWrapper;
    int MediaBrowserCompatSubscriptionCallback;
    int MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi21;
    public BasicMeasure IsEnabledMessage = new BasicMeasure(this);
    public DependencyGraph ColorUtils = new DependencyGraph(this);
    protected BasicMeasure.Measurer MediaBrowserCompatMediaItem1 = null;
    public boolean MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2 = false;
    protected LinearSystem MediaDescriptionCompat = new LinearSystem();
    public int MediaBrowserCompatMediaBrowserServiceCallbackImpl = 0;
    public int MediaMetadataCompat = 0;
    ChainHead[] MediaDescriptionCompat1 = new ChainHead[4];
    ChainHead[] MediaBrowserCompatMediaItem = new ChainHead[4];
    public boolean MediaBrowserCompatMediaBrowserImplBase6 = false;
    public boolean MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection1 = false;
    public boolean MediaDescriptionCompatApi21Impl = false;
    public int MediaDescriptionCompatBuilder = 0;
    public int MediaMetadataCompat1 = 0;
    public int MediaBrowserCompatSubscription = TsExtractor.TS_STREAM_TYPE_AIT;
    public boolean MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi26 = false;
    public boolean MediaDescriptionCompatApi23Impl = false;
    public boolean MediaBrowserCompatMediaBrowserImplBase2 = false;
    int IsEnabledMessageCompanion = 0;
    private WeakReference<ConstraintAnchor> RatingCompat1 = null;
    WeakReference<ConstraintAnchor> FlutterError = null;
    private WeakReference<ConstraintAnchor> RatingCompatStarStyle = null;
    private WeakReference<ConstraintAnchor> MediaMetadataCompatBuilder = null;
    public BasicMeasure.Measure MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection = new BasicMeasure.Measure();

    private boolean ColorUtils(boolean z, int i) {
        boolean z2;
        boolean z3;
        DependencyGraph dependencyGraph = this.ColorUtils;
        boolean z4 = z & true;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = dependencyGraph.IsEnabledMessage.ITrustedWebActivityService[0];
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dependencyGraph.IsEnabledMessage.ITrustedWebActivityService[1];
        int iWakelockPlusApiCompanionExternalSyntheticLambda1 = dependencyGraph.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda1();
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = dependencyGraph.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda0();
        if (z4 && (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT)) {
            Iterator<WidgetRun> it = dependencyGraph.ToggleMessage.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                WidgetRun next = it.next();
                if (next.ToggleMessage == i && !next.ColorUtilsCompanion()) {
                    z4 = false;
                    break;
                }
            }
            if (i == 0) {
                if (z4 && dimensionBehaviour == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                    dependencyGraph.IsEnabledMessage.ITrustedWebActivityService[0] = ConstraintWidget.DimensionBehaviour.FIXED;
                    ConstraintWidgetContainer constraintWidgetContainer = dependencyGraph.IsEnabledMessage;
                    constraintWidgetContainer.WakelockPlusApi(dependencyGraph.IsEnabledMessage(constraintWidgetContainer, 0));
                    DimensionDependency dimensionDependency = dependencyGraph.IsEnabledMessage.ToggleMessageCompanion.FlutterError;
                    ConstraintWidgetContainer constraintWidgetContainer2 = dependencyGraph.IsEnabledMessage;
                    dimensionDependency.ColorUtils(constraintWidgetContainer2.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidgetContainer2.MediaBrowserCompatMediaBrowserImplApi217);
                }
            } else if (z4 && dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                dependencyGraph.IsEnabledMessage.ITrustedWebActivityService[1] = ConstraintWidget.DimensionBehaviour.FIXED;
                ConstraintWidgetContainer constraintWidgetContainer3 = dependencyGraph.IsEnabledMessage;
                constraintWidgetContainer3.ColorUtilsCompanion(dependencyGraph.IsEnabledMessage(constraintWidgetContainer3, 1));
                DimensionDependency dimensionDependency2 = dependencyGraph.IsEnabledMessage.MediaBrowserCompatMediaBrowserImplBase4.FlutterError;
                ConstraintWidgetContainer constraintWidgetContainer4 = dependencyGraph.IsEnabledMessage;
                dimensionDependency2.ColorUtils(constraintWidgetContainer4.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidgetContainer4.IEngagementSignalsCallback);
            }
        }
        if (i == 0) {
            if (dependencyGraph.IsEnabledMessage.ITrustedWebActivityService[0] == ConstraintWidget.DimensionBehaviour.FIXED || dependencyGraph.IsEnabledMessage.ITrustedWebActivityService[0] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                ConstraintWidgetContainer constraintWidgetContainer5 = dependencyGraph.IsEnabledMessage;
                int i2 = (constraintWidgetContainer5.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidgetContainer5.MediaBrowserCompatMediaBrowserImplApi217) + iWakelockPlusApiCompanionExternalSyntheticLambda1;
                dependencyGraph.IsEnabledMessage.ToggleMessageCompanion.IsEnabledMessage.ColorUtils(i2);
                dependencyGraph.IsEnabledMessage.ToggleMessageCompanion.FlutterError.ColorUtils(i2 - iWakelockPlusApiCompanionExternalSyntheticLambda1);
                z2 = true;
            }
            z2 = false;
        } else {
            if (dependencyGraph.IsEnabledMessage.ITrustedWebActivityService[1] == ConstraintWidget.DimensionBehaviour.FIXED || dependencyGraph.IsEnabledMessage.ITrustedWebActivityService[1] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                ConstraintWidgetContainer constraintWidgetContainer6 = dependencyGraph.IsEnabledMessage;
                int i3 = (constraintWidgetContainer6.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidgetContainer6.IEngagementSignalsCallback) + iWakelockPlusApiCompanionExternalSyntheticLambda0;
                dependencyGraph.IsEnabledMessage.MediaBrowserCompatMediaBrowserImplBase4.IsEnabledMessage.ColorUtils(i3);
                dependencyGraph.IsEnabledMessage.MediaBrowserCompatMediaBrowserImplBase4.FlutterError.ColorUtils(i3 - iWakelockPlusApiCompanionExternalSyntheticLambda0);
                z2 = true;
            }
            z2 = false;
        }
        dependencyGraph.ColorUtilsCompanion();
        for (WidgetRun widgetRun : dependencyGraph.ToggleMessage) {
            if (widgetRun.ToggleMessage == i && (widgetRun.WakelockPlusApiCodec != dependencyGraph.IsEnabledMessage || widgetRun.WakelockPlusApi)) {
                widgetRun.IsEnabledMessage();
            }
        }
        for (WidgetRun widgetRun2 : dependencyGraph.ToggleMessage) {
            if (widgetRun2.ToggleMessage == i && (z2 || widgetRun2.WakelockPlusApiCodec != dependencyGraph.IsEnabledMessage)) {
                if (!widgetRun2.WakelockPlusApiCompanioncodec2.Messages_gKt || !widgetRun2.IsEnabledMessage.Messages_gKt || (!(widgetRun2 instanceof ChainRun) && !widgetRun2.FlutterError.Messages_gKt)) {
                    z3 = false;
                    break;
                }
            }
        }
        z3 = true;
        dependencyGraph.IsEnabledMessage.ITrustedWebActivityService[0] = dimensionBehaviour;
        dependencyGraph.IsEnabledMessage.ITrustedWebActivityService[1] = dimensionBehaviour2;
        return z3;
    }

    public final void ColorUtils(Metrics metrics) {
        this.MediaBrowserCompatServiceBinderWrapper = metrics;
        LinearSystem.FlutterError(metrics);
    }

    public final void ArtificialStackFrames(int i) {
        this.MediaBrowserCompatSubscription = i;
        LinearSystem.WakelockPlusApi = (i & 512) == 512;
    }

    @Override // androidx.constraintlayout.solver.widgets.WidgetContainer, androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void ICustomTabsCallbackDefault() {
        this.MediaDescriptionCompat.ColorUtils();
        this.MediaBrowserCompatSearchResultReceiver = 0;
        this.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi21 = 0;
        this.MediaBrowserCompatSubscriptionCallback = 0;
        this.MediaBrowserCompatSearchCallback = 0;
        this.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi26 = false;
        super.ICustomTabsCallbackDefault();
    }

    final void FlutterError(ConstraintAnchor constraintAnchor) {
        WeakReference<ConstraintAnchor> weakReference = this.RatingCompat1;
        if (weakReference != null && weakReference.get() != null) {
            int i = !constraintAnchor.FlutterError ? 0 : constraintAnchor.ColorUtils;
            ConstraintAnchor constraintAnchor2 = this.RatingCompat1.get();
            if (i <= (constraintAnchor2.FlutterError ? constraintAnchor2.ColorUtils : 0)) {
                return;
            }
        }
        this.RatingCompat1 = new WeakReference<>(constraintAnchor);
    }

    final void ColorUtilsCompanion(ConstraintAnchor constraintAnchor) {
        WeakReference<ConstraintAnchor> weakReference = this.RatingCompatStarStyle;
        if (weakReference != null && weakReference.get() != null) {
            int i = !constraintAnchor.FlutterError ? 0 : constraintAnchor.ColorUtils;
            ConstraintAnchor constraintAnchor2 = this.RatingCompatStarStyle.get();
            if (i <= (constraintAnchor2.FlutterError ? constraintAnchor2.ColorUtils : 0)) {
                return;
            }
        }
        this.RatingCompatStarStyle = new WeakReference<>(constraintAnchor);
    }

    public final void IsEnabledMessageCompanion(ConstraintAnchor constraintAnchor) {
        WeakReference<ConstraintAnchor> weakReference = this.MediaMetadataCompatBuilder;
        if (weakReference != null && weakReference.get() != null) {
            int i = !constraintAnchor.FlutterError ? 0 : constraintAnchor.ColorUtils;
            ConstraintAnchor constraintAnchor2 = this.MediaMetadataCompatBuilder.get();
            if (i <= (constraintAnchor2.FlutterError ? constraintAnchor2.ColorUtils : 0)) {
                return;
            }
        }
        this.MediaMetadataCompatBuilder = new WeakReference<>(constraintAnchor);
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void IsEnabledMessageCompanion(boolean z, boolean z2) {
        super.IsEnabledMessageCompanion(z, z2);
        int size = this.RatingCompat.size();
        for (int i = 0; i < size; i++) {
            this.RatingCompat.get(i).IsEnabledMessageCompanion(z, z2);
        }
    }

    public static boolean FlutterError(ConstraintWidget constraintWidget, BasicMeasure.Measurer measurer, BasicMeasure.Measure measure, int i) {
        int i2;
        int i3;
        if (measurer == null) {
            return false;
        }
        measure.ColorUtils = constraintWidget.ITrustedWebActivityService[0];
        measure.WakelockPlusApiCompanionExternalSyntheticLambda1 = constraintWidget.ITrustedWebActivityService[1];
        measure.ColorUtilsCompanion = constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget.MediaBrowserCompatMediaBrowserImplApi217;
        measure.WakelockPlusApiCompanioncodec2 = constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget.IEngagementSignalsCallback;
        measure.ToggleMessageCompanion = false;
        measure.WakelockPlusApiCompanion = i;
        boolean z = measure.ColorUtils == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z2 = measure.WakelockPlusApiCompanionExternalSyntheticLambda1 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z3 = z && constraintWidget.ICustomTabsCallbackStub > 0.0f;
        boolean z4 = z2 && constraintWidget.ICustomTabsCallbackStub > 0.0f;
        if (z && constraintWidget.FlutterError(0) && constraintWidget.INotificationSideChannel == 0 && !z3) {
            measure.ColorUtils = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (z2 && constraintWidget.ITrustedWebActivityServiceStubProxy == 0) {
                measure.ColorUtils = ConstraintWidget.DimensionBehaviour.FIXED;
            }
            z = false;
        }
        if (z2 && constraintWidget.FlutterError(1) && constraintWidget.ITrustedWebActivityServiceStubProxy == 0 && !z4) {
            measure.WakelockPlusApiCompanionExternalSyntheticLambda1 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (z && constraintWidget.INotificationSideChannel == 0) {
                measure.WakelockPlusApiCompanionExternalSyntheticLambda1 = ConstraintWidget.DimensionBehaviour.FIXED;
            }
            z2 = false;
        }
        if (constraintWidget.ColorUtils()) {
            measure.ColorUtils = ConstraintWidget.DimensionBehaviour.FIXED;
            z = false;
        }
        if (constraintWidget.ColorUtilsCompanion()) {
            measure.WakelockPlusApiCompanionExternalSyntheticLambda1 = ConstraintWidget.DimensionBehaviour.FIXED;
            z2 = false;
        }
        if (z3) {
            if (constraintWidget.MediaBrowserCompatItemCallback[0] == 4) {
                measure.ColorUtils = ConstraintWidget.DimensionBehaviour.FIXED;
            } else if (!z2) {
                if (measure.WakelockPlusApiCompanionExternalSyntheticLambda1 == ConstraintWidget.DimensionBehaviour.FIXED) {
                    i3 = measure.WakelockPlusApiCompanioncodec2;
                } else {
                    measure.ColorUtils = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    measurer.FlutterError(constraintWidget, measure);
                    i3 = measure.WakelockPlusApi;
                }
                measure.ColorUtils = ConstraintWidget.DimensionBehaviour.FIXED;
                if (constraintWidget.ICustomTabsService == 0 || constraintWidget.ICustomTabsService == -1) {
                    measure.ColorUtilsCompanion = (int) (constraintWidget.ICustomTabsCallbackStub * i3);
                } else {
                    measure.ColorUtilsCompanion = (int) (constraintWidget.ICustomTabsCallbackStub / i3);
                }
            }
        }
        if (z4) {
            if (constraintWidget.MediaBrowserCompatItemCallback[1] == 4) {
                measure.WakelockPlusApiCompanionExternalSyntheticLambda1 = ConstraintWidget.DimensionBehaviour.FIXED;
            } else if (!z) {
                if (measure.ColorUtils == ConstraintWidget.DimensionBehaviour.FIXED) {
                    i2 = measure.ColorUtilsCompanion;
                } else {
                    measure.WakelockPlusApiCompanionExternalSyntheticLambda1 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    measurer.FlutterError(constraintWidget, measure);
                    i2 = measure.ArtificialStackFrames;
                }
                measure.WakelockPlusApiCompanionExternalSyntheticLambda1 = ConstraintWidget.DimensionBehaviour.FIXED;
                if (constraintWidget.ICustomTabsService == 0 || constraintWidget.ICustomTabsService == -1) {
                    measure.WakelockPlusApiCompanioncodec2 = (int) (i2 / constraintWidget.ICustomTabsCallbackStub);
                } else {
                    measure.WakelockPlusApiCompanioncodec2 = (int) (i2 * constraintWidget.ICustomTabsCallbackStub);
                }
            }
        }
        measurer.FlutterError(constraintWidget, measure);
        constraintWidget.WakelockPlusApi(measure.ArtificialStackFrames);
        constraintWidget.ColorUtilsCompanion(measure.WakelockPlusApi);
        constraintWidget.WakelockPlusApi = measure.ToggleMessage;
        int i4 = measure.Messages_gKt;
        constraintWidget.WakelockPlusApiCodec = i4;
        constraintWidget.WakelockPlusApi = i4 > 0;
        measure.WakelockPlusApiCompanion = BasicMeasure.Measure.IsEnabledMessage;
        return measure.ToggleMessageCompanion;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:580:0x038f A[PHI: r14 r15 r20 r21 r22 r23
      0x038f: PHI (r14v4 int) = (r14v5 int), (r14v7 int) binds: [B:579:0x038d, B:570:0x0360] A[DONT_GENERATE, DONT_INLINE]
      0x038f: PHI (r15v6 int) = (r15v7 int), (r15v9 int) binds: [B:579:0x038d, B:570:0x0360] A[DONT_GENERATE, DONT_INLINE]
      0x038f: PHI (r20v1 boolean) = (r20v2 boolean), (r20v4 boolean) binds: [B:579:0x038d, B:570:0x0360] A[DONT_GENERATE, DONT_INLINE]
      0x038f: PHI (r21v2 java.util.ArrayList<androidx.constraintlayout.solver.widgets.ConstraintWidget>) = 
      (r21v3 java.util.ArrayList<androidx.constraintlayout.solver.widgets.ConstraintWidget>)
      (r21v5 java.util.ArrayList<androidx.constraintlayout.solver.widgets.ConstraintWidget>)
     binds: [B:579:0x038d, B:570:0x0360] A[DONT_GENERATE, DONT_INLINE]
      0x038f: PHI (r22v2 int) = (r22v3 int), (r22v5 int) binds: [B:579:0x038d, B:570:0x0360] A[DONT_GENERATE, DONT_INLINE]
      0x038f: PHI (r23v2 int) = (r23v3 int), (r23v5 int) binds: [B:579:0x038d, B:570:0x0360] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:582:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:583:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:586:0x03a9 A[LOOP:5: B:585:0x03a7->B:586:0x03a9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:588:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:592:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:615:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:618:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:624:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:628:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:629:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:632:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:633:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:635:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:638:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:639:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:642:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:643:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:645:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:646:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:648:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:669:0x0501  */
    /* JADX WARN: Type inference failed for: r0v61 */
    /* JADX WARN: Type inference failed for: r0v62, types: [int] */
    /* JADX WARN: Type inference failed for: r0v99 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v8, types: [androidx.constraintlayout.solver.widgets.ConstraintWidget] */
    /* JADX WARN: Type inference failed for: r14v21, types: [androidx.constraintlayout.solver.widgets.ConstraintWidget] */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r24v0, types: [androidx.constraintlayout.solver.widgets.ConstraintWidget, androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer] */
    /* JADX WARN: Type inference failed for: r2v27, types: [androidx.constraintlayout.solver.widgets.ConstraintWidget] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v47, types: [androidx.constraintlayout.solver.widgets.ConstraintWidget] */
    /* JADX WARN: Type inference failed for: r3v66 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12, types: [int] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14, types: [int] */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24, types: [int] */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33, types: [int] */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v3 */
    @Override // androidx.constraintlayout.solver.widgets.WidgetContainer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ICustomTabsServiceDefault() {
        /*
            Method dump skipped, instruction units count: 1328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer.ICustomTabsServiceDefault():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:552:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:649:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:651:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:656:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:659:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:660:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:662:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:664:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:736:0x047e A[PHI: r12
      0x047e: PHI (r12v28 boolean) = (r12v27 boolean), (r12v27 boolean), (r12v27 boolean), (r12v31 boolean) binds: [B:708:0x0444, B:710:0x0449, B:712:0x044d, B:734:0x047b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:740:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:930:0x049c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long IsEnabledMessage(int r24, int r25, int r26, int r27, int r28, int r29, int r30) {
        /*
            Method dump skipped, instruction units count: 1761
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer.IsEnabledMessage(int, int, int, int, int, int, int):long");
    }

    public final void IsEnabledMessageCompanion(BasicMeasure.Measurer measurer) {
        this.MediaBrowserCompatMediaItem1 = measurer;
        this.ColorUtils.ColorUtilsCompanion = measurer;
    }

    public final LinearSystem IsEnabledMessage() {
        return this.MediaDescriptionCompat;
    }

    public final BasicMeasure.Measurer IsEnabledMessageCompanion() {
        return this.MediaBrowserCompatMediaItem1;
    }
}
