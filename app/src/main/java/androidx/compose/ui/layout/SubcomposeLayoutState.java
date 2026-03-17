package androidx.compose.ui.layout;

import androidx.compose.runtime.CompositionContext;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.unit.Constraints;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u001aB\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR1\u0010\u0010\u001a\u0019\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u000b¢\u0006\u0002\b\u000f8\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012RH\u0010\b\u001a0\u0012\u0004\u0012\u00020\f\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u000b¢\u0006\u0002\b\u000f\u0012\u0004\u0012\u00020\u000e0\u000b¢\u0006\u0002\b\u000f8\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\b\u0010\u0012R1\u0010\u0017\u001a\u0019\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000e0\u000b¢\u0006\u0002\b\u000f8\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0011\u001a\u0004\b\n\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019"}, d2 = {"Landroidx/compose/ui/layout/SubcomposeLayoutState;", "", "<init>", "()V", "Landroidx/compose/ui/layout/SubcomposeSlotReusePolicy;", "p0", "(Landroidx/compose/ui/layout/SubcomposeSlotReusePolicy;)V", "Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState;", "IsEnabledMessage", "Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState;", "ColorUtilsCompanion", "Lkotlin/Function2;", "Landroidx/compose/ui/node/LayoutNode;", "Landroidx/compose/runtime/CompositionContext;", "", "Lkotlin/ExtensionFunctionType;", "ColorUtils", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "Landroidx/compose/ui/layout/SubcomposeMeasureScope;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "IsEnabledMessageCompanion", "FlutterError", "WakelockPlusApiCompanion", "Landroidx/compose/ui/layout/SubcomposeSlotReusePolicy;", "PrecomposedSlotHandle"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SubcomposeLayoutState {
    public static final int ColorUtilsCompanion = 8;
    private final Function2<LayoutNode, CompositionContext, Unit> ColorUtils;
    private final Function2<LayoutNode, SubcomposeLayoutState, Unit> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public LayoutNodeSubcompositionsState ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Function2<LayoutNode, Function2<? super SubcomposeMeasureScope, ? super Constraints, ? extends MeasureResult>, Unit> IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final SubcomposeSlotReusePolicy IsEnabledMessageCompanion;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0007H&J\"\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/layout/SubcomposeLayoutState$PrecomposedSlotHandle;", "", "placeablesCount", "", "getPlaceablesCount", "()I", "dispose", "", "premeasure", FirebaseAnalytics.Param.INDEX, "constraints", "Landroidx/compose/ui/unit/Constraints;", "premeasure-0kLqBqw", "(IJ)V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface PrecomposedSlotHandle {

        /* JADX INFO: renamed from: androidx.compose.ui.layout.SubcomposeLayoutState$PrecomposedSlotHandle$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static void ColorUtilsCompanion() {
            }

            public static int IsEnabledMessage() {
                return 0;
            }
        }

        void ColorUtilsCompanion(int i, long j);

        void FlutterError();

        int IsEnabledMessageCompanion();
    }

    public SubcomposeLayoutState(SubcomposeSlotReusePolicy subcomposeSlotReusePolicy) {
        this.IsEnabledMessageCompanion = subcomposeSlotReusePolicy;
        this.FlutterError = new Function2<LayoutNode, SubcomposeLayoutState, Unit>() { // from class: androidx.compose.ui.layout.SubcomposeLayoutState$setRoot$1
            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Unit invoke(LayoutNode layoutNode, SubcomposeLayoutState subcomposeLayoutState) {
                IsEnabledMessage(layoutNode, subcomposeLayoutState);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessage(LayoutNode layoutNode, SubcomposeLayoutState subcomposeLayoutState) {
                SubcomposeLayoutState subcomposeLayoutState2 = this.IsEnabledMessage;
                LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = layoutNode.ICustomTabsServiceStub;
                if (layoutNodeSubcompositionsState == null) {
                    layoutNodeSubcompositionsState = new LayoutNodeSubcompositionsState(layoutNode, this.IsEnabledMessage.IsEnabledMessageCompanion);
                    layoutNode.ICustomTabsServiceStub = layoutNodeSubcompositionsState;
                }
                subcomposeLayoutState2.ColorUtilsCompanion = layoutNodeSubcompositionsState;
                SubcomposeLayoutState.ColorUtils(this.IsEnabledMessage).IsEnabledMessage();
                LayoutNodeSubcompositionsState layoutNodeSubcompositionsStateColorUtils = SubcomposeLayoutState.ColorUtils(this.IsEnabledMessage);
                SubcomposeSlotReusePolicy subcomposeSlotReusePolicy2 = this.IsEnabledMessage.IsEnabledMessageCompanion;
                if (layoutNodeSubcompositionsStateColorUtils.ICustomTabsCallbackDefault != subcomposeSlotReusePolicy2) {
                    layoutNodeSubcompositionsStateColorUtils.ICustomTabsCallbackDefault = subcomposeSlotReusePolicy2;
                    layoutNodeSubcompositionsStateColorUtils.IsEnabledMessage(false);
                    LayoutNode.IsEnabledMessage(layoutNodeSubcompositionsStateColorUtils.WakelockPlusApiCompanioncodec2, false, false, 3);
                }
            }

            {
                super(2);
            }
        };
        this.ColorUtils = new Function2<LayoutNode, CompositionContext, Unit>() { // from class: androidx.compose.ui.layout.SubcomposeLayoutState$setCompositionContext$1
            public final void ColorUtils(LayoutNode layoutNode, CompositionContext compositionContext) {
                SubcomposeLayoutState.ColorUtils(this.ColorUtils).ColorUtils = compositionContext;
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Unit invoke(LayoutNode layoutNode, CompositionContext compositionContext) {
                ColorUtils(layoutNode, compositionContext);
                return Unit.INSTANCE;
            }

            {
                super(2);
            }
        };
        this.IsEnabledMessage = new Function2<LayoutNode, Function2<? super SubcomposeMeasureScope, ? super Constraints, ? extends MeasureResult>, Unit>() { // from class: androidx.compose.ui.layout.SubcomposeLayoutState$setMeasurePolicy$1
            public final void IsEnabledMessageCompanion(LayoutNode layoutNode, final Function2<? super SubcomposeMeasureScope, ? super Constraints, ? extends MeasureResult> function2) {
                final LayoutNodeSubcompositionsState layoutNodeSubcompositionsStateColorUtils = SubcomposeLayoutState.ColorUtils(this.IsEnabledMessageCompanion);
                layoutNode.IsEnabledMessageCompanion(new LayoutNode.NoIntrinsicsMeasurePolicy(layoutNodeSubcompositionsStateColorUtils.IsEnabledMessage) { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$createMeasurePolicy$1
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    public final MeasureResult IsEnabledMessage(MeasureScope measureScope, List<? extends Measurable> list, long j) {
                        layoutNodeSubcompositionsStateColorUtils.ArtificialStackFrames.ColorUtilsCompanion = measureScope.getColorUtilsCompanion();
                        layoutNodeSubcompositionsStateColorUtils.ArtificialStackFrames.IsEnabledMessageCompanion = measureScope.getIsEnabledMessageCompanion();
                        layoutNodeSubcompositionsStateColorUtils.ArtificialStackFrames.IsEnabledMessage = measureScope.getIsEnabledMessage();
                        if (measureScope.q_() || layoutNodeSubcompositionsStateColorUtils.WakelockPlusApiCompanioncodec2._CREATION == null) {
                            layoutNodeSubcompositionsStateColorUtils.FlutterError = 0;
                            final MeasureResult measureResultInvoke = function2.invoke(layoutNodeSubcompositionsStateColorUtils.ArtificialStackFrames, Constraints.IsEnabledMessageCompanion(j));
                            final int i = layoutNodeSubcompositionsStateColorUtils.FlutterError;
                            final LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = layoutNodeSubcompositionsStateColorUtils;
                            return new MeasureResult() { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$createMeasurePolicy$1$measure-3p2s80s$$inlined$createMeasureResult$2
                                @Override // androidx.compose.ui.layout.MeasureResult
                                public final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
                                    layoutNodeSubcompositionsState.FlutterError = i;
                                    measureResultInvoke.WakelockPlusApiCompanionExternalSyntheticLambda1();
                                    LayoutNodeSubcompositionsState layoutNodeSubcompositionsState2 = layoutNodeSubcompositionsState;
                                    layoutNodeSubcompositionsState2.IsEnabledMessageCompanion(layoutNodeSubcompositionsState2.FlutterError);
                                }

                                @Override // androidx.compose.ui.layout.MeasureResult
                                public final int WakelockPlusApiCompanioncodec2() {
                                    return measureResultInvoke.WakelockPlusApiCompanioncodec2();
                                }

                                @Override // androidx.compose.ui.layout.MeasureResult
                                public final int ArtificialStackFrames() {
                                    return measureResultInvoke.ArtificialStackFrames();
                                }

                                @Override // androidx.compose.ui.layout.MeasureResult
                                public final Map<AlignmentLine, Integer> Messages_gKt() {
                                    return measureResultInvoke.Messages_gKt();
                                }
                            };
                        }
                        layoutNodeSubcompositionsStateColorUtils.ColorUtilsCompanion = 0;
                        final MeasureResult measureResultInvoke2 = function2.invoke(layoutNodeSubcompositionsStateColorUtils.Messages_gKt, Constraints.IsEnabledMessageCompanion(j));
                        final int i2 = layoutNodeSubcompositionsStateColorUtils.ColorUtilsCompanion;
                        final LayoutNodeSubcompositionsState layoutNodeSubcompositionsState2 = layoutNodeSubcompositionsStateColorUtils;
                        return new MeasureResult() { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$createMeasurePolicy$1$measure-3p2s80s$$inlined$createMeasureResult$1
                            @Override // androidx.compose.ui.layout.MeasureResult
                            public final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
                                layoutNodeSubcompositionsState2.ColorUtilsCompanion = i2;
                                measureResultInvoke2.WakelockPlusApiCompanionExternalSyntheticLambda1();
                                LayoutNodeSubcompositionsState layoutNodeSubcompositionsState3 = layoutNodeSubcompositionsState2;
                                CollectionsKt.removeAll(layoutNodeSubcompositionsState3.ToggleMessageCompanion.entrySet(), 
                                /*  JADX ERROR: Method code generation error
                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x000e: INVOKE 
                                      (wrap:java.util.Set<java.util.Map$Entry<java.lang.Object, androidx.compose.ui.layout.SubcomposeLayoutState$PrecomposedSlotHandle>>:0x0002: INVOKE 
                                      (wrap:java.util.Map<java.lang.Object, androidx.compose.ui.layout.SubcomposeLayoutState$PrecomposedSlotHandle>:0x0000: IGET (r0v2 'layoutNodeSubcompositionsState3' androidx.compose.ui.layout.LayoutNodeSubcompositionsState) A[WRAPPED] (LINE:352) androidx.compose.ui.layout.LayoutNodeSubcompositionsState.ArtificialStackFrames java.util.Map)
                                     INTERFACE call: java.util.Map.entrySet():java.util.Set A[MD:():java.util.Set<java.util.Map$Entry<K, V>> (c), WRAPPED] (LINE:2721))
                                      (wrap:kotlin.jvm.functions.Function1<java.util.Map$Entry<java.lang.Object, androidx.compose.ui.layout.SubcomposeLayoutState$PrecomposedSlotHandle>, java.lang.Boolean>:0x000a: CONSTRUCTOR (r0v2 'layoutNodeSubcompositionsState3' androidx.compose.ui.layout.LayoutNodeSubcompositionsState) A[MD:(androidx.compose.ui.layout.LayoutNodeSubcompositionsState):void (m), WRAPPED] call: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$disposeUnusedSlotsInPostLookahead$1.<init>(androidx.compose.ui.layout.LayoutNodeSubcompositionsState):void type: CONSTRUCTOR)
                                     STATIC call: kotlin.collections.CollectionsKt.removeAll(java.lang.Iterable, kotlin.jvm.functions.Function1):boolean A[MD:<T>:(java.lang.Iterable<? extends T>, kotlin.jvm.functions.Function1<? super T, java.lang.Boolean>):boolean (m)] (LINE:2721) in method: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$createMeasurePolicy$1$measure-3p2s80s$$inlined$createMeasureResult$1.WakelockPlusApiCompanionExternalSyntheticLambda1():void, file: classes6.dex
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:305)
                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:284)
                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:412)
                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:303)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                    	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                                    	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                                    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                                    	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                                    	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:299)
                                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:288)
                                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:845)
                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:368)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:305)
                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:284)
                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:412)
                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:303)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                    	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                                    	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                                    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                                    	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                                    	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:299)
                                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:288)
                                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:845)
                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                    	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                                    	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:305)
                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:284)
                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:412)
                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:303)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                    	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                                    	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                                    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                                    	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                                    	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:299)
                                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:288)
                                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:845)
                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:487)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:305)
                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:284)
                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:412)
                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:303)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                    	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                                    	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                                    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                                    	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                                    	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:299)
                                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:288)
                                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:272)
                                    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:159)
                                    	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:103)
                                    	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                                    	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                                    	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                                    	at jadx.core.ProcessClass.process(ProcessClass.java:88)
                                    	at jadx.core.ProcessClass.generateCode(ProcessClass.java:126)
                                    	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:405)
                                    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:393)
                                    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:311)
                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$disposeUnusedSlotsInPostLookahead$1, state: NOT_LOADED
                                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                    	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                                    	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                    	... 137 more
                                    */
                                /*
                                    this = this;
                                    androidx.compose.ui.layout.LayoutNodeSubcompositionsState r0 = r2
                                    int r1 = r3
                                    androidx.compose.ui.layout.LayoutNodeSubcompositionsState.IsEnabledMessageCompanion(r0, r1)
                                    androidx.compose.ui.layout.MeasureResult r0 = r4
                                    r0.WakelockPlusApiCompanionExternalSyntheticLambda1()
                                    androidx.compose.ui.layout.LayoutNodeSubcompositionsState r0 = r2
                                    androidx.compose.ui.layout.LayoutNodeSubcompositionsState.IsEnabledMessageCompanion(r0)
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$createMeasurePolicy$1$measure3p2s80s$$inlined$createMeasureResult$1.WakelockPlusApiCompanionExternalSyntheticLambda1():void");
                            }

                            @Override // androidx.compose.ui.layout.MeasureResult
                            public final int WakelockPlusApiCompanioncodec2() {
                                return measureResultInvoke2.WakelockPlusApiCompanioncodec2();
                            }

                            @Override // androidx.compose.ui.layout.MeasureResult
                            public final int ArtificialStackFrames() {
                                return measureResultInvoke2.ArtificialStackFrames();
                            }

                            @Override // androidx.compose.ui.layout.MeasureResult
                            public final Map<AlignmentLine, Integer> Messages_gKt() {
                                return measureResultInvoke2.Messages_gKt();
                            }
                        };
                    }
                });
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Unit invoke(LayoutNode layoutNode, Function2<? super SubcomposeMeasureScope, ? super Constraints, ? extends MeasureResult> function2) {
                IsEnabledMessageCompanion(layoutNode, function2);
                return Unit.INSTANCE;
            }

            {
                super(2);
            }
        };
    }

    public static final /* synthetic */ LayoutNodeSubcompositionsState ColorUtils(SubcomposeLayoutState subcomposeLayoutState) {
        LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = subcomposeLayoutState.ColorUtilsCompanion;
        if (layoutNodeSubcompositionsState != null) {
            return layoutNodeSubcompositionsState;
        }
        throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout".toString());
    }

    public SubcomposeLayoutState() {
        this(NoOpSubcomposeSlotReusePolicy.INSTANCE);
    }

    public final Function2<LayoutNode, SubcomposeLayoutState, Unit> ColorUtilsCompanion() {
        return this.FlutterError;
    }

    public final Function2<LayoutNode, Function2<? super SubcomposeMeasureScope, ? super Constraints, ? extends MeasureResult>, Unit> IsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    public final Function2<LayoutNode, CompositionContext, Unit> ColorUtils() {
        return this.ColorUtils;
    }
}
