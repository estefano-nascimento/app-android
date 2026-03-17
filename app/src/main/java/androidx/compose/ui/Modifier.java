package androidx.compose.ui;

import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.ObserverNodeOwnerScope;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u0000 \u000f2\u00020\u0001:\u0003\u000f\u0010\u0011J#\u0010\u0006\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J7\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\u0006\u0010\u0005\u001a\u00028\u00002\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0000H¦\u0004¢\u0006\u0004\b\r\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/Modifier;", "", "Lkotlin/Function1;", "Landroidx/compose/ui/Modifier$Element;", "", "p0", "IsEnabledMessageCompanion", "(Lkotlin/jvm/functions/Function1;)Z", CoreConstants.Wrapper.Type.REACT_NATIVE, "Lkotlin/Function2;", "p1", "ColorUtils", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "FlutterError", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "Companion", "Element", "Node"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface Modifier {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.IsEnabledMessage;

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    <R> R ColorUtils(R p0, Function2<? super R, ? super Element, ? extends R> p1);

    Modifier FlutterError(Modifier p0);

    boolean IsEnabledMessageCompanion(Function1<? super Element, Boolean> p0);

    /* JADX INFO: renamed from: androidx.compose.ui.Modifier$-CC, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    public final /* synthetic */ class CC {
        public static Modifier FlutterError(Modifier modifier, Modifier modifier2) {
            return modifier2 != Modifier.INSTANCE ? new CombinedModifier(modifier, modifier2) : modifier;
        }

        static {
            Companion companion = Modifier.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bf\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/Modifier$Element;", "Landroidx/compose/ui/Modifier;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface Element extends Modifier {

        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        public static final class DefaultImpls {
        }

        /* JADX INFO: renamed from: androidx.compose.ui.Modifier$Element$-CC, reason: invalid class name */
        /* JADX INFO: loaded from: classes2.dex */
        public final /* synthetic */ class CC {
            public static Object IsEnabledMessageCompanion(Element element, Object obj, Function2 function2) {
                return function2.invoke(obj, element);
            }

            public static boolean IsEnabledMessageCompanion(Element element, Function1 function1) {
                return ((Boolean) function1.invoke(element)).booleanValue();
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0010¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0010¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0004H\u0010¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0010¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0010¢\u0006\u0004\b\f\u0010\u0003J\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u000e\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010¢\u0006\u0004\b\u000e\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0012H\u0010¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u001b\u001a\u00020\u00158\u0001@\u0001X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u0013\u0010\u001aR$\u0010\u0013\u001a\u0004\u0018\u00010\u00008\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001b\u0010\u000fR(\u0010\u001f\u001a\u0004\u0018\u00010\u00122\b\u0010\r\u001a\u0004\u0018\u00010\u00128\u0001@BX\u0081\u000e¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0011\u0010\u000e\u001a\u00020#8G¢\u0006\u0006\u001a\u0004\b$\u0010%R\"\u0010\u0016\u001a\u00020&8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010'\u001a\u0004\b(\u0010)\"\u0004\b\u0016\u0010*R$\u0010\b\u001a\u00020&2\u0006\u0010\r\u001a\u00020&8\u0007@BX\u0087\u000e¢\u0006\f\n\u0004\b\u000e\u0010'\u001a\u0004\b+\u0010)R\"\u0010,\u001a\u00020\u00158\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b,\u0010\u0017\u001a\u0004\b-\u0010\u0019\"\u0004\b\u0016\u0010\u001aR$\u00100\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u00008\u0007@BX\u0087\u000e¢\u0006\f\n\u0004\b.\u0010\u001c\u001a\u0004\b/\u0010\u001eR\u0016\u0010.\u001a\u00020&8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\b\u0010'R\u0016\u00101\u001a\u00020&8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b1\u0010'R$\u00107\u001a\u0004\u0018\u0001028\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b0\u00103\u001a\u0004\b4\u00105\"\u0004\b\u001b\u00106R$\u00108\u001a\u0004\u0018\u00010\u00008\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b8\u0010\u001c\u001a\u0004\b9\u0010\u001e\"\u0004\b\u0013\u0010\u000fR\u0018\u0010;\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b7\u0010:R\u0014\u0010=\u001a\u00020&8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010)R\"\u0010?\u001a\u00020&8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b=\u0010'\u001a\u0004\b>\u0010)\"\u0004\b\u000e\u0010*"}, d2 = {"Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/DelegatableNode;", "<init>", "()V", "", "IEngagementSignalsCallback", "ICustomTabsServiceStubProxy", "n_", "ToggleMessage", "i_", "IEngagementSignalsCallbackDefault", "ICustomTabsServiceStub", "ICustomTabsService_Parcel", "p0", "ColorUtilsCompanion", "(Landroidx/compose/ui/Modifier$Node;)V", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/node/NodeCoordinator;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/node/NodeCoordinator;)V", "", "FlutterError", "I", "m_", "()I", "(I)V", "ColorUtils", "Landroidx/compose/ui/Modifier$Node;", "ICustomTabsCallback", "()Landroidx/compose/ui/Modifier$Node;", "IsEnabledMessage", "Landroidx/compose/ui/node/NodeCoordinator;", "_BOUNDARY", "()Landroidx/compose/ui/node/NodeCoordinator;", "Lkotlinx/coroutines/CoroutineScope;", "CoroutineDebuggingKt", "()Lkotlinx/coroutines/CoroutineScope;", "", "Z", "ICustomTabsCallbackDefault", "()Z", "(Z)V", "ICustomTabsCallbackStub", "ToggleMessageCompanion", "_CREATION", "WakelockPlusApi", "ICustomTabsService", "WakelockPlusApiCompanion", "Messages_gKt", "Landroidx/compose/ui/node/ObserverNodeOwnerScope;", "Landroidx/compose/ui/node/ObserverNodeOwnerScope;", "ICustomTabsCallback_Parcel", "()Landroidx/compose/ui/node/ObserverNodeOwnerScope;", "(Landroidx/compose/ui/node/ObserverNodeOwnerScope;)V", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCodec", "ICustomTabsCallbackStubProxy", "Lkotlinx/coroutines/CoroutineScope;", "ArtificialStackFrames", "h_", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ICustomTabsServiceDefault", "WakelockPlusApiCompanioncodec2"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static abstract class Node implements DelegatableNode {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private boolean FlutterError;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private boolean ToggleMessage;
        private NodeCoordinator IsEnabledMessage;
        private Node IsEnabledMessageCompanion;
        private boolean Messages_gKt;

        /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
        private boolean WakelockPlusApi;
        private int ToggleMessageCompanion;
        private Node WakelockPlusApiCodec;

        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
        private ObserverNodeOwnerScope WakelockPlusApiCompanionExternalSyntheticLambda1;

        /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
        private boolean WakelockPlusApiCompanioncodec2;

        /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
        private CoroutineScope ArtificialStackFrames;

        /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
        private Node WakelockPlusApiCompanion = this;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private int ColorUtils = -1;

        public void ToggleMessage() {
        }

        public boolean h_() {
            return true;
        }

        public void i_() {
        }

        public void n_() {
        }

        public final CoroutineScope CoroutineDebuggingKt() {
            CoroutineScope coroutineScope = this.ArtificialStackFrames;
            if (coroutineScope != null) {
                return coroutineScope;
            }
            Node node = this;
            CoroutineScope coroutineScopeIsEnabledMessage = CoroutineScopeKt.IsEnabledMessage(DelegatableNodeKt.FlutterError((DelegatableNode) node).getWakelockPlusApiCompanionExternalSyntheticLambda1().plus(JobKt.IsEnabledMessage((Job) DelegatableNodeKt.FlutterError((DelegatableNode) node).getWakelockPlusApiCompanionExternalSyntheticLambda1().get(Job.FlutterError))));
            this.ArtificialStackFrames = coroutineScopeIsEnabledMessage;
            return coroutineScopeIsEnabledMessage;
        }

        public void IEngagementSignalsCallback() {
            if (!(!this.ToggleMessage)) {
                throw new IllegalStateException("node attached multiple times".toString());
            }
            if (this.IsEnabledMessage == null) {
                throw new IllegalStateException("attach invoked on a node without a coordinator".toString());
            }
            this.ToggleMessage = true;
            this.WakelockPlusApi = true;
        }

        public void ICustomTabsServiceStub() {
            if (!this.ToggleMessage) {
                throw new IllegalStateException("Must run markAsAttached() prior to runAttachLifecycle".toString());
            }
            if (!this.WakelockPlusApi) {
                throw new IllegalStateException("Must run runAttachLifecycle() only once after markAsAttached()".toString());
            }
            this.WakelockPlusApi = false;
            n_();
            this.Messages_gKt = true;
        }

        public void ICustomTabsService_Parcel() {
            if (!this.ToggleMessage) {
                throw new IllegalStateException("node detached multiple times".toString());
            }
            if (this.IsEnabledMessage == null) {
                throw new IllegalStateException("detach invoked on a node without a coordinator".toString());
            }
            if (!this.Messages_gKt) {
                throw new IllegalStateException("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()".toString());
            }
            this.Messages_gKt = false;
            ToggleMessage();
        }

        public void ICustomTabsServiceStubProxy() {
            if (!this.ToggleMessage) {
                throw new IllegalStateException("Cannot detach a node that is not attached".toString());
            }
            if (!(!this.WakelockPlusApi)) {
                throw new IllegalStateException("Must run runAttachLifecycle() before markAsDetached()".toString());
            }
            if (!(!this.Messages_gKt)) {
                throw new IllegalStateException("Must run runDetachLifecycle() before markAsDetached()".toString());
            }
            this.ToggleMessage = false;
            CoroutineScope coroutineScope = this.ArtificialStackFrames;
            if (coroutineScope != null) {
                CoroutineScopeKt.IsEnabledMessage(coroutineScope, new ModifierNodeDetachedCancellationException());
                this.ArtificialStackFrames = null;
            }
        }

        public void IEngagementSignalsCallbackDefault() {
            if (!this.ToggleMessage) {
                throw new IllegalStateException("reset() called on an unattached node".toString());
            }
            i_();
        }

        public final void ColorUtilsCompanion(Function0<Unit> p0) {
            DelegatableNodeKt.FlutterError((DelegatableNode) this).ColorUtilsCompanion(p0);
        }

        public void IsEnabledMessageCompanion(NodeCoordinator p0) {
            this.IsEnabledMessage = p0;
        }

        public final void ColorUtilsCompanion(boolean z) {
            this.WakelockPlusApiCompanioncodec2 = z;
        }

        public final void IsEnabledMessageCompanion(Node node) {
            this.WakelockPlusApiCodec = node;
        }

        public final void ColorUtils(ObserverNodeOwnerScope observerNodeOwnerScope) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = observerNodeOwnerScope;
        }

        public final void FlutterError(int i) {
            this.ToggleMessageCompanion = i;
        }

        public final void FlutterError(boolean z) {
            this.FlutterError = z;
        }

        public final void ColorUtils(Node node) {
            this.IsEnabledMessageCompanion = node;
        }

        public final void ColorUtilsCompanion(Node p0) {
            this.WakelockPlusApiCompanion = p0;
        }

        public final void IsEnabledMessageCompanion(int i) {
            this.ColorUtils = i;
        }

        /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from getter */
        public final boolean getToggleMessage() {
            return this.ToggleMessage;
        }

        /* JADX INFO: renamed from: ICustomTabsServiceDefault, reason: from getter */
        public final boolean getWakelockPlusApiCompanioncodec2() {
            return this.WakelockPlusApiCompanioncodec2;
        }

        /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from getter */
        public final Node getWakelockPlusApiCodec() {
            return this.WakelockPlusApiCodec;
        }

        /* JADX INFO: renamed from: ICustomTabsCallback_Parcel, reason: from getter */
        public final ObserverNodeOwnerScope getWakelockPlusApiCompanionExternalSyntheticLambda1() {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        }

        @Override // androidx.compose.ui.node.DelegatableNode
        /* JADX INFO: renamed from: ICustomTabsService, reason: from getter */
        public final Node getWakelockPlusApiCompanion() {
            return this.WakelockPlusApiCompanion;
        }

        /* JADX INFO: renamed from: _CREATION, reason: from getter */
        public final int getToggleMessageCompanion() {
            return this.ToggleMessageCompanion;
        }

        /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from getter */
        public final boolean getFlutterError() {
            return this.FlutterError;
        }

        /* JADX INFO: renamed from: _BOUNDARY, reason: from getter */
        public final NodeCoordinator getIsEnabledMessage() {
            return this.IsEnabledMessage;
        }

        /* JADX INFO: renamed from: ICustomTabsCallback, reason: from getter */
        public final Node getIsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion;
        }

        /* JADX INFO: renamed from: m_, reason: from getter */
        public final int getColorUtils() {
            return this.ColorUtils;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ7\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\n2\u0006\u0010\u0007\u001a\u00028\u00002\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0096\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013"}, d2 = {"Landroidx/compose/ui/Modifier$Companion;", "Landroidx/compose/ui/Modifier;", "<init>", "()V", "Lkotlin/Function1;", "Landroidx/compose/ui/Modifier$Element;", "", "p0", "IsEnabledMessageCompanion", "(Lkotlin/jvm/functions/Function1;)Z", CoreConstants.Wrapper.Type.REACT_NATIVE, "Lkotlin/Function2;", "p1", "ColorUtils", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "FlutterError", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "", "toString", "()Ljava/lang/String;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion implements Modifier {
        static final /* synthetic */ Companion IsEnabledMessage = new Companion();

        @Override // androidx.compose.ui.Modifier
        public final <R> R ColorUtils(R p0, Function2<? super R, ? super Element, ? extends R> p1) {
            return p0;
        }

        @Override // androidx.compose.ui.Modifier
        public final Modifier FlutterError(Modifier p0) {
            return p0;
        }

        @Override // androidx.compose.ui.Modifier
        public final boolean IsEnabledMessageCompanion(Function1<? super Element, Boolean> p0) {
            return true;
        }

        private Companion() {
        }

        public final String toString() {
            return "Modifier";
        }
    }
}
