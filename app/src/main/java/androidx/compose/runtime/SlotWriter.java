package androidx.compose.runtime;

import androidx.compose.runtime.Composer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u000b\b\u0000\u0018\u0000 R2\u00020\u0001:\u0001RB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0017J\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0007¢\u0006\u0004\b\u0019\u0010\u000eJ\u0015\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\tJ'\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u0013J\u001d\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001fJ\u0015\u0010 \u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b \u0010\u0011J\u0017\u0010!\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\tJ\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\"J\u0015\u0010#\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b#\u0010\u0011J+\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0$2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u000f¢\u0006\u0004\b\r\u0010%J\u0017\u0010&\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010\tJ+\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0$2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010'J\u001f\u0010\r\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\"J\u0017\u0010(\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b(\u0010\u001cJ\u0015\u0010)\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b)\u0010\u0013J\u000f\u0010!\u001a\u00020\u0007H\u0002¢\u0006\u0004\b!\u0010\u000eJG\u0010\u000b\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062&\u0010\u0015\u001a\"\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020+\u0018\u00010*j\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020+\u0018\u0001`,H\u0002¢\u0006\u0004\b\u000b\u0010-J\r\u0010\u001e\u001a\u00020\u000f¢\u0006\u0004\b\u001e\u0010.J\u001f\u0010\u000b\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u001fJ'\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u001aJ\u000f\u0010&\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010\u0018J\u0017\u0010\r\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\r\u0010/J)\u0010\u000b\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000b\u00100J\u000f\u0010#\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b#\u00101J\r\u0010 \u001a\u00020\u0006¢\u0006\u0004\b \u0010\u0018J\r\u0010\u001d\u001a\u00020\u0007¢\u0006\u0004\b\u001d\u0010\u000eJ\u0019\u00102\u001a\u0004\u0018\u00010+2\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b2\u00103J\r\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u000eJ3\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0019\u00104J\u000f\u00106\u001a\u000205H\u0016¢\u0006\u0004\b6\u00107J\u001f\u0010!\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\b\u0010/J\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\tJ!\u0010\r\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\r\u00108J\u001b\u0010\u000b\u001a\u00020\u0006*\u0002092\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010:J\u001b\u0010!\u001a\u00020\u0006*\u0002092\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010:J\u001b\u0010\u0019\u001a\u00020\u0006*\u0002092\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010:R&\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\n0;j\b\u0012\u0004\u0012\u00020\n`<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010=R\u001e\u0010!\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000f8\u0007@BX\u0086\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010>R\u001e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068\u0007@BX\u0086\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010?R\u001e\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068\u0007@BX\u0086\u000e¢\u0006\u0006\n\u0004\b\b\u0010?R\u0016\u0010\b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010?R\u0016\u0010\u001d\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010?R\u0014\u0010#\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010AR\u0016\u0010 \u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010?R\u0016\u0010\u001e\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010?R\u0016\u0010\u001b\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010BR\u0016\u0010\u0012\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010?R\u0016\u0010\u0010\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010?R\u0014\u0010)\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010AR\u001e\u0010&\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068\u0007@BX\u0086\u000e¢\u0006\u0006\n\u0004\b(\u0010?R\u0018\u0010(\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u001e\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010HR\u0016\u0010I\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010?R\u0016\u0010K\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010?R\u0016\u0010J\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010?R6\u00102\u001a\"\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020+\u0018\u00010*j\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020+\u0018\u0001`,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010N\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010AR\u001a\u0010O\u001a\u00020\u00028\u0001X\u0080\u0004¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\b\u001b\u0010Q"}, d2 = {"Landroidx/compose/runtime/SlotWriter;", "", "Landroidx/compose/runtime/SlotTable;", "p0", "<init>", "(Landroidx/compose/runtime/SlotTable;)V", "", "", "IsEnabledMessageCompanion", "(I)V", "Landroidx/compose/runtime/Anchor;", "IsEnabledMessage", "(I)Landroidx/compose/runtime/Anchor;", "ColorUtils", "()V", "", "ArtificialStackFrames", "(I)Z", "WakelockPlusApiCodec", "(I)I", "p1", "p2", "p3", "(IIII)I", "()I", "ColorUtilsCompanion", "(III)V", "ToggleMessageCompanion", "(I)Ljava/lang/Object;", "Messages_gKt", "WakelockPlusApiCompanion", "(II)Z", "ToggleMessage", "FlutterError", "(II)V", "WakelockPlusApi", "", "(Landroidx/compose/runtime/SlotTable;I)Ljava/util/List;", "WakelockPlusApiCompanioncodec2", "(Landroidx/compose/runtime/SlotTable;)Ljava/util/List;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Ljava/util/HashMap;", "Landroidx/compose/runtime/GroupSourceInformation;", "Lkotlin/collections/IsEnabledMessage;", "(IILjava/util/HashMap;)Z", "()Z", "(Ljava/lang/Object;)V", "(IILjava/lang/Object;)Ljava/lang/Object;", "()Ljava/lang/Object;", "_CREATION", "(I)Landroidx/compose/runtime/GroupSourceInformation;", "(ILjava/lang/Object;ZLjava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "(ILjava/lang/Object;)V", "", "([II)I", "Ljava/util/ArrayList;", "Lkotlin/collections/ColorUtilsCompanion;", "Ljava/util/ArrayList;", "Z", "I", "Landroidx/compose/runtime/IntStack;", "Landroidx/compose/runtime/IntStack;", "[I", "CoroutineDebuggingKt", "Landroidx/compose/runtime/PrioritySet;", "ICustomTabsCallbackStubProxy", "Landroidx/compose/runtime/PrioritySet;", "", "[Ljava/lang/Object;", "_BOUNDARY", "ICustomTabsCallback", "ICustomTabsCallbackDefault", "Ljava/util/HashMap;", "ICustomTabsCallbackStub", "ICustomTabsService", "ICustomTabsCallback_Parcel", "Landroidx/compose/runtime/SlotTable;", "()Landroidx/compose/runtime/SlotTable;", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SlotWriter {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    public Object[] CoroutineDebuggingKt;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public int IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public ArrayList<Anchor> ColorUtils;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    public int ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    HashMap<Anchor, GroupSourceInformation> _CREATION;

    /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from kotlin metadata */
    private PrioritySet WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final SlotTable ICustomTabsCallback_Parcel;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    boolean FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public int ColorUtilsCompanion;
    public int ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    public int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    public int Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    public int[] ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    public int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    public int WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    public int ArtificialStackFrames;
    public int _BOUNDARY;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    public int ICustomTabsCallback;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int ColorUtils = 8;

    /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
    private final IntStack ICustomTabsService = new IntStack();

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    final IntStack WakelockPlusApi = new IntStack();

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private final IntStack WakelockPlusApiCompanionExternalSyntheticLambda1 = new IntStack();

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    public int WakelockPlusApiCompanioncodec2 = -1;

    public static final /* synthetic */ int FlutterError(int i, int i2, int i3, int i4) {
        return i > i2 ? -(((i4 - i3) - i) + 1) : i;
    }

    public static int IsEnabledMessageCompanion(int p0, int p1, int p2, int p3) {
        return p0 > p1 ? -(((p3 - p2) - p0) + 1) : p0;
    }

    public SlotWriter(SlotTable slotTable) {
        this.ICustomTabsCallback_Parcel = slotTable;
        this.ToggleMessageCompanion = slotTable.IsEnabledMessage;
        this.CoroutineDebuggingKt = slotTable.ColorUtils;
        this.ColorUtils = slotTable.ColorUtilsCompanion;
        this._CREATION = slotTable.Messages_gKt;
        this.WakelockPlusApiCompanion = slotTable.IsEnabledMessageCompanion;
        this.ToggleMessage = (this.ToggleMessageCompanion.length / 5) - slotTable.IsEnabledMessageCompanion;
        this.ICustomTabsCallback = slotTable.WakelockPlusApiCompanion;
        this._BOUNDARY = this.CoroutineDebuggingKt.length - slotTable.WakelockPlusApiCompanion;
        this.ICustomTabsCallbackDefault = slotTable.IsEnabledMessageCompanion;
        this.ColorUtilsCompanion = slotTable.IsEnabledMessageCompanion;
    }

    public static final /* synthetic */ int ColorUtilsCompanion(SlotWriter slotWriter, int i) {
        int[] iArr = slotWriter.ToggleMessageCompanion;
        if (i >= slotWriter.WakelockPlusApiCompanion) {
            i += slotWriter.ToggleMessage;
        }
        return slotWriter.IsEnabledMessage(iArr, i);
    }

    public static final /* synthetic */ boolean IsEnabledMessageCompanion(SlotWriter slotWriter, int i) {
        if (i >= 0) {
            int[] iArr = slotWriter.ToggleMessageCompanion;
            if (i >= slotWriter.WakelockPlusApiCompanion) {
                i += slotWriter.ToggleMessage;
            }
            if (SlotTableKt.ColorUtilsCompanion(iArr, i)) {
                return true;
            }
        }
        return false;
    }

    public final boolean ColorUtilsCompanion(int p0, int p1) {
        int length;
        int iWakelockPlusApiCompanion;
        if (p1 == this.WakelockPlusApiCompanioncodec2) {
            length = this.ColorUtilsCompanion;
        } else {
            IntStack intStack = this.ICustomTabsService;
            if (p1 > (intStack.ColorUtilsCompanion > 0 ? intStack.IsEnabledMessageCompanion[intStack.ColorUtilsCompanion - 1] : 0)) {
                iWakelockPlusApiCompanion = WakelockPlusApiCompanion(p1);
            } else {
                IntStack intStack2 = this.ICustomTabsService;
                int i = intStack2.ColorUtilsCompanion;
                int i2 = 0;
                while (true) {
                    if (i2 >= i) {
                        i2 = -1;
                        break;
                    }
                    if (intStack2.IsEnabledMessageCompanion[i2] == p1) {
                        break;
                    }
                    i2++;
                }
                if (i2 < 0) {
                    iWakelockPlusApiCompanion = WakelockPlusApiCompanion(p1);
                } else {
                    length = ((this.ToggleMessageCompanion.length / 5) - this.ToggleMessage) - this.WakelockPlusApi.IsEnabledMessageCompanion[i2];
                }
            }
            length = iWakelockPlusApiCompanion + p1;
        }
        return p0 > p1 && p0 < length;
    }

    public final Object WakelockPlusApi() {
        if (this.WakelockPlusApiCodec > 0) {
            IsEnabledMessageCompanion(1, this.WakelockPlusApiCompanioncodec2);
        }
        Object[] objArr = this.CoroutineDebuggingKt;
        int i = this.IsEnabledMessageCompanion;
        this.IsEnabledMessageCompanion = i + 1;
        if (i >= this.ICustomTabsCallback) {
            i += this._BOUNDARY;
        }
        return objArr[i];
    }

    public final void ColorUtils() {
        int i = this.WakelockPlusApiCodec;
        this.WakelockPlusApiCodec = i + 1;
        if (i == 0) {
            this.WakelockPlusApi.FlutterError(((this.ToggleMessageCompanion.length / 5) - this.ToggleMessage) - this.ColorUtilsCompanion);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ColorUtilsCompanion(int p0, Object p1, boolean p2, Object p3) {
        int iWakelockPlusApi;
        GroupSourceInformation groupSourceInformation_CREATION;
        int i = this.WakelockPlusApiCompanioncodec2;
        byte b = this.WakelockPlusApiCodec > 0;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError(this.ArtificialStackFrames);
        if (b != false) {
            FlutterError(1);
            int i2 = this.IsEnabledMessage;
            int i3 = i2 >= this.WakelockPlusApiCompanion ? this.ToggleMessage + i2 : i2;
            int i4 = p1 != Composer.Companion.ColorUtils ? 1 : 0;
            int i5 = (p2 || p3 == Composer.Companion.ColorUtils) ? 0 : 1;
            SlotTableKt.FlutterError(this.ToggleMessageCompanion, i3, p0, p2, i4, i5, this.WakelockPlusApiCompanioncodec2, this.IsEnabledMessageCompanion);
            this.Messages_gKt = this.IsEnabledMessageCompanion;
            int i6 = (p2 ? 1 : 0) + i4 + i5;
            if (i6 > 0) {
                IsEnabledMessageCompanion(i6, i2);
                Object[] objArr = this.CoroutineDebuggingKt;
                int i7 = this.IsEnabledMessageCompanion;
                if (p2) {
                    objArr[i7] = p3;
                    i7++;
                }
                if (i4 != 0) {
                    objArr[i7] = p1;
                    i7++;
                }
                if (i5 != 0) {
                    objArr[i7] = p3;
                    i7++;
                }
                this.IsEnabledMessageCompanion = i7;
            }
            this.ArtificialStackFrames = 0;
            iWakelockPlusApi = i2 + 1;
            this.WakelockPlusApiCompanioncodec2 = i2;
            this.IsEnabledMessage = iWakelockPlusApi;
            if (i >= 0 && (groupSourceInformation_CREATION = _CREATION(i)) != null) {
                groupSourceInformation_CREATION.IsEnabledMessage(this, i2);
            }
        } else {
            this.ICustomTabsService.FlutterError(i);
            this.WakelockPlusApi.FlutterError(((this.ToggleMessageCompanion.length / 5) - this.ToggleMessage) - this.ColorUtilsCompanion);
            int i8 = this.IsEnabledMessage;
            int i9 = i8 >= this.WakelockPlusApiCompanion ? this.ToggleMessage + i8 : i8;
            if (!Intrinsics.areEqual(p3, Composer.Companion.ColorUtils)) {
                if (!p2) {
                    IsEnabledMessageCompanion(p3);
                } else {
                    ColorUtils(this.IsEnabledMessage, p3);
                }
            }
            this.IsEnabledMessageCompanion = ColorUtilsCompanion(this.ToggleMessageCompanion, i9);
            int[] iArr = this.ToggleMessageCompanion;
            int i10 = this.IsEnabledMessage + 1;
            if (i10 >= this.WakelockPlusApiCompanion) {
                i10 += this.ToggleMessage;
            }
            this.Messages_gKt = IsEnabledMessage(iArr, i10);
            this.ArtificialStackFrames = SlotTableKt.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ToggleMessageCompanion, i9);
            this.WakelockPlusApiCompanioncodec2 = i8;
            this.IsEnabledMessage = i8 + 1;
            iWakelockPlusApi = i8 + SlotTableKt.WakelockPlusApi(this.ToggleMessageCompanion, i9);
        }
        this.ColorUtilsCompanion = iWakelockPlusApi;
    }

    public final void ColorUtilsCompanion(int p0) {
        if (this.WakelockPlusApiCodec > 0) {
            ComposerKt.IsEnabledMessage("Cannot call ensureStarted() while inserting".toString());
            throw new KotlinNothingValueException();
        }
        int i = this.WakelockPlusApiCompanioncodec2;
        if (i != p0) {
            if (p0 < i || p0 >= this.ColorUtilsCompanion) {
                StringBuilder sb = new StringBuilder("Started group at ");
                sb.append(p0);
                sb.append(" must be a subgroup of the group at ");
                sb.append(i);
                ComposerKt.IsEnabledMessage(sb.toString().toString());
                throw new KotlinNothingValueException();
            }
            int i2 = this.IsEnabledMessage;
            int i3 = this.IsEnabledMessageCompanion;
            int i4 = this.Messages_gKt;
            this.IsEnabledMessage = p0;
            ArtificialStackFrames();
            this.IsEnabledMessage = i2;
            this.IsEnabledMessageCompanion = i3;
            this.Messages_gKt = i4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean WakelockPlusApiCompanion() {
        /*
            r7 = this;
            int r0 = r7.WakelockPlusApiCodec
            if (r0 != 0) goto L6c
            int r0 = r7.IsEnabledMessage
            int r1 = r7.IsEnabledMessageCompanion
            int r2 = r7.ToggleMessage()
            int r3 = r7.WakelockPlusApiCompanioncodec2
            androidx.compose.runtime.GroupSourceInformation r3 = r7._CREATION(r3)
            if (r3 == 0) goto L31
            if (r0 < 0) goto L2b
            int[] r4 = r7.ToggleMessageCompanion
            int r5 = r4.length
            int r5 = r5 / 5
            int r6 = r7.ToggleMessage
            int r5 = r5 - r6
            if (r0 >= r5) goto L2b
            java.util.ArrayList<androidx.compose.runtime.Anchor> r5 = r7.ColorUtils
            int r4 = r4.length
            int r4 = r4 / 5
            int r4 = r4 - r6
            androidx.compose.runtime.Anchor r4 = androidx.compose.runtime.SlotTableKt.IsEnabledMessage(r5, r0, r4)
            goto L2c
        L2b:
            r4 = 0
        L2c:
            if (r4 == 0) goto L31
            r3.FlutterError(r4)
        L31:
            androidx.compose.runtime.PrioritySet r3 = r7.WakelockPlusApiCompanionExternalSyntheticLambda0
            if (r3 == 0) goto L53
        L35:
            java.util.List<java.lang.Integer> r4 = r3.IsEnabledMessage
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            r4 = r4 ^ 1
            if (r4 == 0) goto L53
            java.util.List<java.lang.Integer> r4 = r3.IsEnabledMessage
            java.lang.Object r4 = kotlin.collections.CollectionsKt.first(r4)
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            if (r4 < r0) goto L53
            r3.ColorUtilsCompanion()
            goto L35
        L53:
            int r3 = r7.IsEnabledMessage
            int r3 = r3 - r0
            boolean r3 = r7.IsEnabledMessage(r0, r3)
            int r4 = r7.IsEnabledMessageCompanion
            int r4 = r4 - r1
            int r5 = r0 + (-1)
            r7.IsEnabledMessage(r1, r4, r5)
            r7.IsEnabledMessage = r0
            r7.IsEnabledMessageCompanion = r1
            int r0 = r7.ArtificialStackFrames
            int r0 = r0 - r2
            r7.ArtificialStackFrames = r0
            return r3
        L6c:
            java.lang.String r0 = "Cannot remove group while inserting"
            java.lang.String r0 = r0.toString()
            androidx.compose.runtime.ComposerKt.IsEnabledMessage(r0)
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.SlotWriter.WakelockPlusApiCompanion():boolean");
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J@\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\fH\u0002¨\u0006\u000f"}, d2 = {"Landroidx/compose/runtime/SlotWriter$Companion;", "", "()V", "moveGroup", "", "Landroidx/compose/runtime/Anchor;", "fromWriter", "Landroidx/compose/runtime/SlotWriter;", "fromIndex", "", "toWriter", "updateFromCursor", "", "updateToCursor", "removeSourceGroup", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static final /* synthetic */ List FlutterError(SlotWriter slotWriter, int i, SlotWriter slotWriter2, boolean z) {
            return ColorUtils(slotWriter, i, slotWriter2, true, true, false);
        }

        public static /* synthetic */ List ColorUtilsCompanion(SlotWriter slotWriter, int i, SlotWriter slotWriter2, boolean z) {
            return ColorUtils(slotWriter, i, slotWriter2, false, z, true);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private static List<Anchor> ColorUtils(SlotWriter slotWriter, int i, SlotWriter slotWriter2, boolean z, boolean z2, boolean z3) {
            boolean z4;
            ArrayList arrayListEmptyList;
            HashMap map;
            int i2;
            int iWakelockPlusApiCompanion = slotWriter.WakelockPlusApiCompanion(i);
            int i3 = i + iWakelockPlusApiCompanion;
            int iColorUtilsCompanion = SlotWriter.ColorUtilsCompanion(slotWriter, i);
            int iColorUtilsCompanion2 = SlotWriter.ColorUtilsCompanion(slotWriter, i3);
            int i4 = iColorUtilsCompanion2 - iColorUtilsCompanion;
            boolean zIsEnabledMessageCompanion = SlotWriter.IsEnabledMessageCompanion(slotWriter, i);
            slotWriter2.FlutterError(iWakelockPlusApiCompanion);
            slotWriter2.IsEnabledMessageCompanion(i4, slotWriter2.IsEnabledMessage);
            if (slotWriter.WakelockPlusApiCompanion < i3) {
                slotWriter.WakelockPlusApiCompanioncodec2(i3);
            }
            if (slotWriter.ICustomTabsCallback < iColorUtilsCompanion2) {
                slotWriter.ColorUtils(iColorUtilsCompanion2, i3);
            }
            int[] iArr = slotWriter2.ToggleMessageCompanion;
            int i5 = slotWriter2.IsEnabledMessage;
            ArraysKt.copyInto(slotWriter.ToggleMessageCompanion, iArr, i5 * 5, i * 5, i3 * 5);
            Object[] objArr = slotWriter2.CoroutineDebuggingKt;
            int i6 = slotWriter2.IsEnabledMessageCompanion;
            ArraysKt.copyInto(slotWriter.CoroutineDebuggingKt, objArr, i6, iColorUtilsCompanion, iColorUtilsCompanion2);
            int i7 = slotWriter2.WakelockPlusApiCompanioncodec2;
            SlotTableKt.ColorUtilsCompanion(iArr, i5, i7);
            int i8 = i5 - i;
            int i9 = i5 + iWakelockPlusApiCompanion;
            int iIsEnabledMessage = i6 - slotWriter2.IsEnabledMessage(iArr, i5);
            int i10 = slotWriter2.ICustomTabsCallbackDefault;
            int i11 = slotWriter2._BOUNDARY;
            int length = objArr.length;
            int i12 = i10;
            int i13 = i5;
            while (true) {
                z4 = 0;
                if (i13 >= i9) {
                    break;
                }
                if (i13 != i5) {
                    i2 = i9;
                    SlotTableKt.ColorUtilsCompanion(iArr, i13, SlotTableKt.ArtificialStackFrames(iArr, i13) + i8);
                } else {
                    i2 = i9;
                }
                int i14 = i5;
                SlotTableKt.IsEnabledMessageCompanion(iArr, i13, SlotWriter.FlutterError(slotWriter2.IsEnabledMessage(iArr, i13) + iIsEnabledMessage, i12 >= i13 ? slotWriter2.ICustomTabsCallback : 0, i11, length));
                if (i13 == i12) {
                    i12++;
                }
                i13++;
                i5 = i14;
                i9 = i2;
            }
            int i15 = i5;
            int i16 = i9;
            slotWriter2.ICustomTabsCallbackDefault = i12;
            int iIsEnabledMessageCompanion = SlotTableKt.IsEnabledMessageCompanion(slotWriter.ColorUtils, i, (slotWriter.ToggleMessageCompanion.length / 5) - slotWriter.ToggleMessage);
            int iIsEnabledMessageCompanion2 = SlotTableKt.IsEnabledMessageCompanion(slotWriter.ColorUtils, i3, (slotWriter.ToggleMessageCompanion.length / 5) - slotWriter.ToggleMessage);
            if (iIsEnabledMessageCompanion < iIsEnabledMessageCompanion2) {
                ArrayList arrayList = slotWriter.ColorUtils;
                ArrayList arrayList2 = new ArrayList(iIsEnabledMessageCompanion2 - iIsEnabledMessageCompanion);
                for (int i17 = iIsEnabledMessageCompanion; i17 < iIsEnabledMessageCompanion2; i17++) {
                    Anchor anchor = (Anchor) arrayList.get(i17);
                    anchor.ColorUtilsCompanion += i8;
                    arrayList2.add(anchor);
                }
                slotWriter2.ColorUtils.addAll(SlotTableKt.IsEnabledMessageCompanion(slotWriter2.ColorUtils, slotWriter2.IsEnabledMessage, (slotWriter2.ToggleMessageCompanion.length / 5) - slotWriter2.ToggleMessage), arrayList2);
                arrayList.subList(iIsEnabledMessageCompanion, iIsEnabledMessageCompanion2).clear();
                arrayListEmptyList = arrayList2;
            } else {
                arrayListEmptyList = CollectionsKt.emptyList();
            }
            if ((!arrayListEmptyList.isEmpty()) && (map = slotWriter._CREATION) != null) {
                HashMap map2 = slotWriter2._CREATION;
                int size = arrayListEmptyList.size();
                for (int i18 = 0; i18 < size; i18++) {
                    Anchor anchor2 = arrayListEmptyList.get(i18);
                    GroupSourceInformation groupSourceInformation = (GroupSourceInformation) map.get(anchor2);
                    if (groupSourceInformation != null) {
                        map.remove(anchor2);
                        if (map2 == null) {
                            Companion companion = SlotWriter.INSTANCE;
                            map2 = new HashMap();
                            slotWriter2._CREATION = map2;
                        }
                        map2.put(anchor2, groupSourceInformation);
                    }
                }
                if (map.isEmpty()) {
                    slotWriter._CREATION = null;
                }
            }
            int i19 = slotWriter2.WakelockPlusApiCompanioncodec2;
            GroupSourceInformation groupSourceInformation_CREATION = slotWriter2._CREATION(i7);
            if (groupSourceInformation_CREATION != null) {
                int iWakelockPlusApi = i19 + 1;
                int i20 = slotWriter2.IsEnabledMessage;
                int i21 = -1;
                while (iWakelockPlusApi < i20) {
                    i21 = iWakelockPlusApi;
                    iWakelockPlusApi = SlotTableKt.WakelockPlusApi(slotWriter2.ToggleMessageCompanion, iWakelockPlusApi) + iWakelockPlusApi;
                }
                groupSourceInformation_CREATION.ColorUtils(slotWriter2, i21, i20);
            }
            int iFlutterError = slotWriter.FlutterError(slotWriter.ToggleMessageCompanion, i);
            if (z3) {
                if (!z) {
                    boolean zIsEnabledMessage = slotWriter.IsEnabledMessage(i, iWakelockPlusApiCompanion);
                    slotWriter.IsEnabledMessage(iColorUtilsCompanion, i4, i - 1);
                    z4 = zIsEnabledMessage;
                } else {
                    boolean z5 = iFlutterError >= 0;
                    if (z5) {
                        slotWriter.ArtificialStackFrames();
                        slotWriter.IsEnabledMessageCompanion(iFlutterError - slotWriter.IsEnabledMessage);
                        slotWriter.ArtificialStackFrames();
                    }
                    slotWriter.IsEnabledMessageCompanion(i - slotWriter.IsEnabledMessage);
                    boolean zWakelockPlusApiCompanion = slotWriter.WakelockPlusApiCompanion();
                    if (z5) {
                        slotWriter.Messages_gKt();
                        slotWriter.IsEnabledMessage();
                        slotWriter.Messages_gKt();
                        slotWriter.IsEnabledMessage();
                    }
                    z4 = zWakelockPlusApiCompanion;
                }
            }
            if ((!z4) != 0) {
                slotWriter2.ArtificialStackFrames += SlotTableKt.Messages_gKt(iArr, i15) ? 1 : SlotTableKt.WakelockPlusApiCompanionExternalSyntheticLambda0(iArr, i15);
                if (z2) {
                    slotWriter2.IsEnabledMessage = i16;
                    slotWriter2.IsEnabledMessageCompanion = i6 + i4;
                }
                if (zIsEnabledMessageCompanion) {
                    slotWriter2.ColorUtils(i7);
                }
                return arrayListEmptyList;
            }
            ComposerKt.IsEnabledMessage("Unexpectedly removed anchors".toString());
            throw new KotlinNothingValueException();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final List<Anchor> ColorUtils(SlotTable slotTable, int i) {
        if (this.WakelockPlusApiCodec > 0) {
            if (i == 0 && this.IsEnabledMessage == 0 && this.ICustomTabsCallback_Parcel.IsEnabledMessageCompanion == 0 && SlotTableKt.WakelockPlusApi(slotTable.IsEnabledMessage, i) == slotTable.IsEnabledMessageCompanion) {
                int[] iArr = this.ToggleMessageCompanion;
                Object[] objArr = this.CoroutineDebuggingKt;
                ArrayList<Anchor> arrayList = this.ColorUtils;
                HashMap<Anchor, GroupSourceInformation> map = this._CREATION;
                int[] iArr2 = slotTable.IsEnabledMessage;
                int i2 = slotTable.IsEnabledMessageCompanion;
                Object[] objArr2 = slotTable.ColorUtils;
                int i3 = slotTable.WakelockPlusApiCompanion;
                HashMap<Anchor, GroupSourceInformation> map2 = slotTable.Messages_gKt;
                this.ToggleMessageCompanion = iArr2;
                this.CoroutineDebuggingKt = objArr2;
                this.ColorUtils = slotTable.ColorUtilsCompanion;
                this.WakelockPlusApiCompanion = i2;
                this.ToggleMessage = (iArr2.length / 5) - i2;
                this.ICustomTabsCallback = i3;
                this._BOUNDARY = objArr2.length - i3;
                this.ICustomTabsCallbackDefault = i2;
                this._CREATION = map2;
                slotTable.ColorUtils(iArr, 0, objArr, 0, arrayList, map);
                return this.ColorUtils;
            }
            SlotWriter slotWriterColorUtils = slotTable.ColorUtils();
            try {
                return Companion.FlutterError(slotWriterColorUtils, i, this, false);
            } finally {
                slotWriterColorUtils.IsEnabledMessageCompanion();
            }
        }
        ComposerKt.IsEnabledMessage("Check failed".toString());
        throw new KotlinNothingValueException();
    }

    public final List<Anchor> ColorUtilsCompanion(SlotTable slotTable) {
        if (this.WakelockPlusApiCodec <= 0 && WakelockPlusApiCompanion(this.IsEnabledMessage + 1) == 1) {
            int i = this.IsEnabledMessage;
            int i2 = this.IsEnabledMessageCompanion;
            int i3 = this.Messages_gKt;
            IsEnabledMessageCompanion(1);
            ArtificialStackFrames();
            ColorUtils();
            SlotWriter slotWriterColorUtils = slotTable.ColorUtils();
            try {
                List<Anchor> listColorUtilsCompanion = Companion.ColorUtilsCompanion(slotWriterColorUtils, 2, this, true);
                slotWriterColorUtils.IsEnabledMessageCompanion();
                ColorUtilsCompanion();
                IsEnabledMessage();
                this.IsEnabledMessage = i;
                this.IsEnabledMessageCompanion = i2;
                this.Messages_gKt = i3;
                return listColorUtilsCompanion;
            } catch (Throwable th) {
                slotWriterColorUtils.IsEnabledMessageCompanion();
                throw th;
            }
        }
        ComposerKt.IsEnabledMessage("Check failed".toString());
        throw new KotlinNothingValueException();
    }

    public static /* synthetic */ void WakelockPlusApiCompanionExternalSyntheticLambda1(SlotWriter slotWriter) {
        int i = slotWriter.WakelockPlusApiCompanioncodec2;
        int i2 = i >= slotWriter.WakelockPlusApiCompanion ? slotWriter.ToggleMessage + i : i;
        if (SlotTableKt.WakelockPlusApiCompanion(slotWriter.ToggleMessageCompanion, i2)) {
            return;
        }
        SlotTableKt.ICustomTabsCallbackDefault(slotWriter.ToggleMessageCompanion, i2);
        if (SlotTableKt.ColorUtils(slotWriter.ToggleMessageCompanion, i2)) {
            return;
        }
        int[] iArr = slotWriter.ToggleMessageCompanion;
        if (i >= slotWriter.WakelockPlusApiCompanion) {
            i += slotWriter.ToggleMessage;
        }
        int iArtificialStackFrames = SlotTableKt.ArtificialStackFrames(iArr, i);
        if (iArtificialStackFrames <= -2) {
            iArtificialStackFrames = ((slotWriter.ToggleMessageCompanion.length / 5) - slotWriter.ToggleMessage) + iArtificialStackFrames + 2;
        }
        slotWriter.ColorUtils(iArtificialStackFrames);
    }

    public final void FlutterError() {
        PrioritySet prioritySet = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (prioritySet == null) {
            return;
        }
        while (true) {
            boolean z = true;
            if (!(!prioritySet.IsEnabledMessage.isEmpty())) {
                return;
            }
            int iColorUtilsCompanion = prioritySet.ColorUtilsCompanion();
            int i = this.WakelockPlusApiCompanion;
            int i2 = iColorUtilsCompanion >= i ? this.ToggleMessage + iColorUtilsCompanion : iColorUtilsCompanion;
            int iWakelockPlusApi = iColorUtilsCompanion + 1;
            int iWakelockPlusApi2 = SlotTableKt.WakelockPlusApi(this.ToggleMessageCompanion, iColorUtilsCompanion >= i ? this.ToggleMessage + iColorUtilsCompanion : iColorUtilsCompanion);
            while (true) {
                if (iWakelockPlusApi >= iColorUtilsCompanion + iWakelockPlusApi2) {
                    z = false;
                    break;
                } else {
                    if (SlotTableKt.ColorUtilsCompanion(this.ToggleMessageCompanion, iWakelockPlusApi >= this.WakelockPlusApiCompanion ? this.ToggleMessage + iWakelockPlusApi : iWakelockPlusApi)) {
                        break;
                    } else {
                        iWakelockPlusApi += SlotTableKt.WakelockPlusApi(this.ToggleMessageCompanion, iWakelockPlusApi >= this.WakelockPlusApiCompanion ? this.ToggleMessage + iWakelockPlusApi : iWakelockPlusApi);
                    }
                }
            }
            if (SlotTableKt.ColorUtils(this.ToggleMessageCompanion, i2) != z) {
                SlotTableKt.ColorUtilsCompanion(this.ToggleMessageCompanion, i2, z);
                int iFlutterError = FlutterError(this.ToggleMessageCompanion, iColorUtilsCompanion);
                if (iFlutterError >= 0) {
                    prioritySet.ColorUtils(iFlutterError);
                }
            }
        }
    }

    public final void ColorUtils(int p0) {
        if (p0 >= 0) {
            PrioritySet prioritySet = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            if (prioritySet == null) {
                prioritySet = new PrioritySet(null, 1, 0 == true ? 1 : 0);
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = prioritySet;
            }
            prioritySet.ColorUtils(p0);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SlotWriter(current = ");
        sb.append(this.IsEnabledMessage);
        sb.append(" end=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(" size = ");
        sb.append((this.ToggleMessageCompanion.length / 5) - this.ToggleMessage);
        sb.append(" gap=");
        sb.append(this.WakelockPlusApiCompanion);
        sb.append('-');
        sb.append(this.WakelockPlusApiCompanion + this.ToggleMessage);
        sb.append(')');
        return sb.toString();
    }

    private final int WakelockPlusApiCompanioncodec2() {
        int length = (this.ToggleMessageCompanion.length / 5) - this.ToggleMessage;
        IntStack intStack = this.WakelockPlusApi;
        int[] iArr = intStack.IsEnabledMessageCompanion;
        int i = intStack.ColorUtilsCompanion - 1;
        intStack.ColorUtilsCompanion = i;
        int i2 = length - iArr[i];
        this.ColorUtilsCompanion = i2;
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void WakelockPlusApiCompanioncodec2(int p0) {
        int i = this.ToggleMessage;
        int i2 = this.WakelockPlusApiCompanion;
        if (i2 != p0) {
            if (!this.ColorUtils.isEmpty()) {
                FlutterError(i2, p0);
            }
            if (i > 0) {
                int[] iArr = this.ToggleMessageCompanion;
                int i3 = p0 * 5;
                int i4 = i * 5;
                int i5 = i2 * 5;
                if (p0 < i2) {
                    ArraysKt.copyInto(iArr, iArr, i4 + i3, i3, i5);
                } else {
                    ArraysKt.copyInto(iArr, iArr, i5, i5 + i4, i3 + i4);
                }
            }
            if (p0 < i2) {
                i2 = p0 + i;
            }
            int length = this.ToggleMessageCompanion.length / 5;
            if (i2 >= length) {
                ComposerKt.IsEnabledMessage("Check failed".toString());
                throw new KotlinNothingValueException();
            }
            while (i2 < length) {
                int iArtificialStackFrames = SlotTableKt.ArtificialStackFrames(this.ToggleMessageCompanion, i2);
                int length2 = iArtificialStackFrames <= -2 ? ((this.ToggleMessageCompanion.length / 5) - this.ToggleMessage) + iArtificialStackFrames + 2 : iArtificialStackFrames;
                if (length2 >= p0) {
                    length2 = -((((this.ToggleMessageCompanion.length / 5) - this.ToggleMessage) - length2) + 2);
                }
                if (length2 != iArtificialStackFrames) {
                    SlotTableKt.ColorUtilsCompanion(this.ToggleMessageCompanion, i2, length2);
                }
                i2++;
                if (i2 == p0) {
                    i2 += i;
                }
            }
        }
        this.WakelockPlusApiCompanion = p0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ColorUtils(int p0, int p1) {
        int i = this._BOUNDARY;
        int i2 = this.ICustomTabsCallback;
        int i3 = this.ICustomTabsCallbackDefault;
        if (i2 != p0) {
            Object[] objArr = this.CoroutineDebuggingKt;
            if (p0 < i2) {
                ArraysKt.copyInto(objArr, objArr, p0 + i, p0, i2);
            } else {
                ArraysKt.copyInto(objArr, objArr, i2, i2 + i, p0 + i);
            }
        }
        int iMin = Math.min(p1 + 1, (this.ToggleMessageCompanion.length / 5) - this.ToggleMessage);
        if (i3 != iMin) {
            int length = this.CoroutineDebuggingKt.length - i;
            if (iMin < i3) {
                int i4 = this.WakelockPlusApiCompanion;
                int i5 = iMin >= i4 ? this.ToggleMessage + iMin : iMin;
                if (i3 >= i4) {
                    i3 += this.ToggleMessage;
                }
                while (i5 < i3) {
                    int iIsEnabledMessage = SlotTableKt.IsEnabledMessage(this.ToggleMessageCompanion, i5);
                    if (iIsEnabledMessage >= 0) {
                        SlotTableKt.IsEnabledMessageCompanion(this.ToggleMessageCompanion, i5, -((length - iIsEnabledMessage) + 1));
                        i5++;
                        if (i5 == i4) {
                            i5 += this.ToggleMessage;
                        }
                    } else {
                        ComposerKt.IsEnabledMessage("Unexpected anchor value, expected a positive anchor".toString());
                        throw new KotlinNothingValueException();
                    }
                }
            } else {
                int i6 = this.WakelockPlusApiCompanion;
                if (i3 >= i6) {
                    i3 += this.ToggleMessage;
                }
                int i7 = iMin >= i6 ? this.ToggleMessage + iMin : iMin;
                while (i3 < i7) {
                    int iIsEnabledMessage2 = SlotTableKt.IsEnabledMessage(this.ToggleMessageCompanion, i3);
                    if (iIsEnabledMessage2 < 0) {
                        SlotTableKt.IsEnabledMessageCompanion(this.ToggleMessageCompanion, i3, iIsEnabledMessage2 + length + 1);
                        i3++;
                        if (i3 == this.WakelockPlusApiCompanion) {
                            i3 += this.ToggleMessage;
                        }
                    } else {
                        ComposerKt.IsEnabledMessage("Unexpected anchor value, expected a negative anchor".toString());
                        throw new KotlinNothingValueException();
                    }
                }
            }
            this.ICustomTabsCallbackDefault = iMin;
        }
        this.ICustomTabsCallback = p0;
    }

    public final void FlutterError(int p0) {
        if (p0 > 0) {
            int i = this.IsEnabledMessage;
            WakelockPlusApiCompanioncodec2(i);
            int i2 = this.WakelockPlusApiCompanion;
            int i3 = this.ToggleMessage;
            int[] iArr = this.ToggleMessageCompanion;
            int length = iArr.length / 5;
            int i4 = length - i3;
            if (i3 < p0) {
                int iMax = Math.max(Math.max(length * 2, i4 + p0), 32);
                int[] iArr2 = new int[iMax * 5];
                int i5 = iMax - i4;
                ArraysKt.copyInto(iArr, iArr2, 0, 0, i2 * 5);
                ArraysKt.copyInto(iArr, iArr2, (i2 + i5) * 5, (i3 + i2) * 5, length * 5);
                this.ToggleMessageCompanion = iArr2;
                i3 = i5;
            }
            int i6 = this.ColorUtilsCompanion;
            if (i6 >= i2) {
                this.ColorUtilsCompanion = i6 + p0;
            }
            int i7 = i2 + p0;
            this.WakelockPlusApiCompanion = i7;
            this.ToggleMessage = i3 - p0;
            int iWakelockPlusApiCodec = i4 > 0 ? WakelockPlusApiCodec(i + p0) : 0;
            int i8 = this.ICustomTabsCallbackDefault >= i2 ? this.ICustomTabsCallback : 0;
            int i9 = this._BOUNDARY;
            int length2 = this.CoroutineDebuggingKt.length;
            if (iWakelockPlusApiCodec > i8) {
                iWakelockPlusApiCodec = -(((length2 - i9) - iWakelockPlusApiCodec) + 1);
            }
            for (int i10 = i2; i10 < i7; i10++) {
                SlotTableKt.IsEnabledMessageCompanion(this.ToggleMessageCompanion, i10, iWakelockPlusApiCodec);
            }
            int i11 = this.ICustomTabsCallbackDefault;
            if (i11 >= i2) {
                this.ICustomTabsCallbackDefault = i11 + p0;
            }
        }
    }

    public final void IsEnabledMessageCompanion(int p0, int p1) {
        if (p0 > 0) {
            ColorUtils(this.IsEnabledMessageCompanion, p1);
            int i = this.ICustomTabsCallback;
            int i2 = this._BOUNDARY;
            if (i2 < p0) {
                Object[] objArr = this.CoroutineDebuggingKt;
                int length = objArr.length;
                int i3 = length - i2;
                int iMax = Math.max(Math.max(length * 2, i3 + p0), 32);
                Object[] objArr2 = new Object[iMax];
                for (int i4 = 0; i4 < iMax; i4++) {
                    objArr2[i4] = null;
                }
                int i5 = iMax - i3;
                ArraysKt.copyInto(objArr, objArr2, 0, 0, i);
                ArraysKt.copyInto(objArr, objArr2, i + i5, i2 + i, length);
                this.CoroutineDebuggingKt = objArr2;
                i2 = i5;
            }
            int i6 = this.Messages_gKt;
            if (i6 >= i) {
                this.Messages_gKt = i6 + p0;
            }
            this.ICustomTabsCallback = i + p0;
            this._BOUNDARY = i2 - p0;
        }
    }

    public final boolean IsEnabledMessage(int p0, int p1) {
        if (p1 > 0) {
            ArrayList<Anchor> arrayList = this.ColorUtils;
            WakelockPlusApiCompanioncodec2(p0);
            zIsEnabledMessage = arrayList.isEmpty() ^ true ? IsEnabledMessage(p0, p1, this._CREATION) : false;
            this.WakelockPlusApiCompanion = p0;
            this.ToggleMessage += p1;
            int i = this.ICustomTabsCallbackDefault;
            if (i > p0) {
                this.ICustomTabsCallbackDefault = Math.max(p0, i - p1);
            }
            int i2 = this.ColorUtilsCompanion;
            if (i2 >= this.WakelockPlusApiCompanion) {
                this.ColorUtilsCompanion = i2 - p1;
            }
            int i3 = this.WakelockPlusApiCompanioncodec2;
            if (ArtificialStackFrames(i3)) {
                ColorUtils(i3);
            }
        }
        return zIsEnabledMessage;
    }

    public final void IsEnabledMessage(int p0, int p1, int p2) {
        if (p1 > 0) {
            int i = this._BOUNDARY;
            int i2 = p0 + p1;
            ColorUtils(i2, p2);
            this.ICustomTabsCallback = p0;
            this._BOUNDARY = i + p1;
            ArraysKt.fill(this.CoroutineDebuggingKt, (Object) null, p0, i2);
            int i3 = this.Messages_gKt;
            if (i3 >= p0) {
                this.Messages_gKt = i3 - p1;
            }
        }
    }

    private final void FlutterError(int p0, int p1) {
        Anchor anchor;
        int i;
        Anchor anchor2;
        int i2;
        int i3;
        int length = (this.ToggleMessageCompanion.length / 5) - this.ToggleMessage;
        if (p0 < p1) {
            for (int iIsEnabledMessageCompanion = SlotTableKt.IsEnabledMessageCompanion(this.ColorUtils, p0, length); iIsEnabledMessageCompanion < this.ColorUtils.size() && (i2 = (anchor2 = this.ColorUtils.get(iIsEnabledMessageCompanion)).ColorUtilsCompanion) < 0 && (i3 = i2 + length) < p1; iIsEnabledMessageCompanion++) {
                anchor2.ColorUtilsCompanion = i3;
            }
            return;
        }
        for (int iIsEnabledMessageCompanion2 = SlotTableKt.IsEnabledMessageCompanion(this.ColorUtils, p1, length); iIsEnabledMessageCompanion2 < this.ColorUtils.size() && (i = (anchor = this.ColorUtils.get(iIsEnabledMessageCompanion2)).ColorUtilsCompanion) >= 0; iIsEnabledMessageCompanion2++) {
            anchor.ColorUtilsCompanion = -(length - i);
        }
    }

    private final boolean IsEnabledMessage(int p0, int p1, HashMap<Anchor, GroupSourceInformation> p2) {
        int i = p1 + p0;
        int iIsEnabledMessageCompanion = SlotTableKt.IsEnabledMessageCompanion(this.ColorUtils, i, (this.ToggleMessageCompanion.length / 5) - this.ToggleMessage);
        if (iIsEnabledMessageCompanion >= this.ColorUtils.size()) {
            iIsEnabledMessageCompanion--;
        }
        int i2 = iIsEnabledMessageCompanion + 1;
        int i3 = 0;
        while (iIsEnabledMessageCompanion >= 0) {
            Anchor anchor = this.ColorUtils.get(iIsEnabledMessageCompanion);
            int length = anchor.ColorUtilsCompanion;
            if (length < 0) {
                length += (this.ToggleMessageCompanion.length / 5) - this.ToggleMessage;
            }
            if (length < p0) {
                break;
            }
            if (length < i) {
                anchor.ColorUtilsCompanion = Integer.MIN_VALUE;
                if (p2 != null) {
                    p2.remove(anchor);
                }
                if (i3 == 0) {
                    i3 = iIsEnabledMessageCompanion + 1;
                }
                i2 = iIsEnabledMessageCompanion;
            }
            iIsEnabledMessageCompanion--;
        }
        boolean z = i2 < i3;
        if (z) {
            this.ColorUtils.subList(i2, i3).clear();
        }
        return z;
    }

    public final int IsEnabledMessage(int[] iArr, int i) {
        if (i >= this.ToggleMessageCompanion.length / 5) {
            return this.CoroutineDebuggingKt.length - this._BOUNDARY;
        }
        int iIsEnabledMessage = SlotTableKt.IsEnabledMessage(iArr, i);
        return iIsEnabledMessage < 0 ? (this.CoroutineDebuggingKt.length - this._BOUNDARY) + iIsEnabledMessage + 1 : iIsEnabledMessage;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int ColorUtilsCompanion(int[] iArr, int i) {
        if (i >= this.ToggleMessageCompanion.length / 5) {
            return this.CoroutineDebuggingKt.length - this._BOUNDARY;
        }
        int iICustomTabsCallback = SlotTableKt.ICustomTabsCallback(iArr, i);
        return iICustomTabsCallback < 0 ? (this.CoroutineDebuggingKt.length - this._BOUNDARY) + iICustomTabsCallback + 1 : iICustomTabsCallback;
    }

    public static final /* synthetic */ int ColorUtils(SlotWriter slotWriter, int i) {
        return i >= slotWriter.ICustomTabsCallback ? i + slotWriter._BOUNDARY : i;
    }

    public static final /* synthetic */ int FlutterError(SlotWriter slotWriter, int i) {
        return i >= slotWriter.WakelockPlusApiCompanion ? i + slotWriter.ToggleMessage : i;
    }

    private final boolean ArtificialStackFrames(int p0) {
        if (p0 >= 0) {
            int[] iArr = this.ToggleMessageCompanion;
            if (p0 >= this.WakelockPlusApiCompanion) {
                p0 += this.ToggleMessage;
            }
            if (SlotTableKt.ColorUtils(iArr, p0)) {
                return true;
            }
        }
        return false;
    }

    private final int WakelockPlusApiCodec(int p0) {
        int[] iArr = this.ToggleMessageCompanion;
        if (p0 >= this.WakelockPlusApiCompanion) {
            p0 += this.ToggleMessage;
        }
        return IsEnabledMessage(iArr, p0);
    }

    public final void ColorUtilsCompanion(int p0, int p1, int p2) {
        if (p0 >= this.WakelockPlusApiCompanion) {
            p0 = -((((this.ToggleMessageCompanion.length / 5) - this.ToggleMessage) - p0) + 2);
        }
        while (p2 < p1) {
            SlotTableKt.ColorUtilsCompanion(this.ToggleMessageCompanion, p2 >= this.WakelockPlusApiCompanion ? this.ToggleMessage + p2 : p2, p0);
            int iWakelockPlusApi = SlotTableKt.WakelockPlusApi(this.ToggleMessageCompanion, p2 >= this.WakelockPlusApiCompanion ? this.ToggleMessage + p2 : p2) + p2;
            ColorUtilsCompanion(p2, iWakelockPlusApi, p2 + 1);
            p2 = iWakelockPlusApi;
        }
    }

    public final int FlutterError(int[] iArr, int i) {
        if (i >= this.WakelockPlusApiCompanion) {
            i += this.ToggleMessage;
        }
        int iArtificialStackFrames = SlotTableKt.ArtificialStackFrames(iArr, i);
        return iArtificialStackFrames <= -2 ? ((this.ToggleMessageCompanion.length / 5) - this.ToggleMessage) + iArtificialStackFrames + 2 : iArtificialStackFrames;
    }

    public final void ColorUtils(int p0, Object p1) {
        int i = p0 >= this.WakelockPlusApiCompanion ? this.ToggleMessage + p0 : p0;
        int[] iArr = this.ToggleMessageCompanion;
        if (i >= iArr.length || !SlotTableKt.Messages_gKt(iArr, i)) {
            StringBuilder sb = new StringBuilder("Updating the node of a group at ");
            sb.append(p0);
            sb.append(" that was not created with as a node group");
            ComposerKt.IsEnabledMessage(sb.toString().toString());
            throw new KotlinNothingValueException();
        }
        Object[] objArr = this.CoroutineDebuggingKt;
        int iIsEnabledMessage = IsEnabledMessage(this.ToggleMessageCompanion, i);
        if (iIsEnabledMessage >= this.ICustomTabsCallback) {
            iIsEnabledMessage += this._BOUNDARY;
        }
        objArr[iIsEnabledMessage] = p1;
    }

    public final void IsEnabledMessageCompanion(int p0) {
        if (p0 < 0) {
            ComposerKt.IsEnabledMessage("Cannot seek backwards".toString());
            throw new KotlinNothingValueException();
        }
        if (this.WakelockPlusApiCodec > 0) {
            throw new IllegalStateException("Cannot call seek() while inserting".toString());
        }
        if (p0 == 0) {
            return;
        }
        int i = this.IsEnabledMessage + p0;
        if (i < this.WakelockPlusApiCompanioncodec2 || i > this.ColorUtilsCompanion) {
            StringBuilder sb = new StringBuilder("Cannot seek outside the current group (");
            sb.append(this.WakelockPlusApiCompanioncodec2);
            sb.append('-');
            sb.append(this.ColorUtilsCompanion);
            sb.append(')');
            ComposerKt.IsEnabledMessage(sb.toString().toString());
            throw new KotlinNothingValueException();
        }
        this.IsEnabledMessage = i;
        int[] iArr = this.ToggleMessageCompanion;
        if (i >= this.WakelockPlusApiCompanion) {
            i += this.ToggleMessage;
        }
        int iIsEnabledMessage = IsEnabledMessage(iArr, i);
        this.IsEnabledMessageCompanion = iIsEnabledMessage;
        this.Messages_gKt = iIsEnabledMessage;
    }

    public final void IsEnabledMessageCompanion() {
        this.FlutterError = true;
        if (this.ICustomTabsService.ColorUtilsCompanion == 0) {
            WakelockPlusApiCompanioncodec2((this.ToggleMessageCompanion.length / 5) - this.ToggleMessage);
            ColorUtils(this.CoroutineDebuggingKt.length - this._BOUNDARY, this.WakelockPlusApiCompanion);
            int i = this.ICustomTabsCallback;
            ArraysKt.fill(this.CoroutineDebuggingKt, (Object) null, i, this._BOUNDARY + i);
            FlutterError();
        }
        this.ICustomTabsCallback_Parcel.IsEnabledMessageCompanion(this, this.ToggleMessageCompanion, this.WakelockPlusApiCompanion, this.CoroutineDebuggingKt, this.ICustomTabsCallback, this.ColorUtils, this._CREATION);
    }

    public final int IsEnabledMessage() {
        boolean z = this.WakelockPlusApiCodec > 0;
        int i = this.IsEnabledMessage;
        int i2 = this.ColorUtilsCompanion;
        int i3 = this.WakelockPlusApiCompanioncodec2;
        int i4 = i3 >= this.WakelockPlusApiCompanion ? this.ToggleMessage + i3 : i3;
        int i5 = this.ArtificialStackFrames;
        int i6 = i - i3;
        boolean zMessages_gKt = SlotTableKt.Messages_gKt(this.ToggleMessageCompanion, i4);
        if (z) {
            SlotTableKt.ColorUtils(this.ToggleMessageCompanion, i4, i6);
            SlotTableKt.FlutterError(this.ToggleMessageCompanion, i4, i5);
            IntStack intStack = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            int[] iArr = intStack.IsEnabledMessageCompanion;
            int i7 = intStack.ColorUtilsCompanion - 1;
            intStack.ColorUtilsCompanion = i7;
            this.ArtificialStackFrames = iArr[i7] + (zMessages_gKt ? 1 : i5);
            this.WakelockPlusApiCompanioncodec2 = FlutterError(this.ToggleMessageCompanion, i3);
        } else if (i == i2) {
            int iWakelockPlusApi = SlotTableKt.WakelockPlusApi(this.ToggleMessageCompanion, i4);
            int iWakelockPlusApiCompanionExternalSyntheticLambda0 = SlotTableKt.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ToggleMessageCompanion, i4);
            SlotTableKt.ColorUtils(this.ToggleMessageCompanion, i4, i6);
            SlotTableKt.FlutterError(this.ToggleMessageCompanion, i4, i5);
            IntStack intStack2 = this.ICustomTabsService;
            int[] iArr2 = intStack2.IsEnabledMessageCompanion;
            int i8 = intStack2.ColorUtilsCompanion - 1;
            intStack2.ColorUtilsCompanion = i8;
            int i9 = iArr2[i8];
            WakelockPlusApiCompanioncodec2();
            this.WakelockPlusApiCompanioncodec2 = i9;
            int iFlutterError = FlutterError(this.ToggleMessageCompanion, i3);
            IntStack intStack3 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            int[] iArr3 = intStack3.IsEnabledMessageCompanion;
            int i10 = intStack3.ColorUtilsCompanion - 1;
            intStack3.ColorUtilsCompanion = i10;
            int i11 = iArr3[i10];
            this.ArtificialStackFrames = i11;
            if (iFlutterError == i9) {
                this.ArtificialStackFrames = i11 + (zMessages_gKt ? 0 : i5 - iWakelockPlusApiCompanionExternalSyntheticLambda0);
            } else {
                int i12 = i6 - iWakelockPlusApi;
                int i13 = zMessages_gKt ? 0 : i5 - iWakelockPlusApiCompanionExternalSyntheticLambda0;
                if (i12 != 0 || i13 != 0) {
                    while (iFlutterError != 0 && iFlutterError != i9 && (i13 != 0 || i12 != 0)) {
                        int i14 = iFlutterError >= this.WakelockPlusApiCompanion ? this.ToggleMessage + iFlutterError : iFlutterError;
                        if (i12 != 0) {
                            SlotTableKt.ColorUtils(this.ToggleMessageCompanion, i14, SlotTableKt.WakelockPlusApi(this.ToggleMessageCompanion, i14) + i12);
                        }
                        if (i13 != 0) {
                            int[] iArr4 = this.ToggleMessageCompanion;
                            SlotTableKt.FlutterError(iArr4, i14, SlotTableKt.WakelockPlusApiCompanionExternalSyntheticLambda0(iArr4, i14) + i13);
                        }
                        if (SlotTableKt.Messages_gKt(this.ToggleMessageCompanion, i14)) {
                            i13 = 0;
                        }
                        iFlutterError = FlutterError(this.ToggleMessageCompanion, iFlutterError);
                    }
                }
                this.ArtificialStackFrames += i13;
            }
        } else {
            ComposerKt.IsEnabledMessage("Expected to be at the end of a group".toString());
            throw new KotlinNothingValueException();
        }
        return i5;
    }

    public final void ColorUtilsCompanion() {
        int i = this.WakelockPlusApiCodec;
        if (i <= 0) {
            throw new IllegalStateException("Unbalanced begin/end insert".toString());
        }
        int i2 = i - 1;
        this.WakelockPlusApiCodec = i2;
        if (i2 == 0) {
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion == this.ICustomTabsService.ColorUtilsCompanion) {
                WakelockPlusApiCompanioncodec2();
            } else {
                ComposerKt.IsEnabledMessage("startGroup/endGroup mismatch while inserting".toString());
                throw new KotlinNothingValueException();
            }
        }
    }

    public final Object ToggleMessageCompanion(int p0) {
        if (p0 >= this.WakelockPlusApiCompanion) {
            p0 += this.ToggleMessage;
        }
        if (SlotTableKt.ToggleMessage(this.ToggleMessageCompanion, p0)) {
            Object[] objArr = this.CoroutineDebuggingKt;
            int[] iArr = this.ToggleMessageCompanion;
            return objArr[IsEnabledMessage(iArr, p0) + SlotTableKt.ColorUtils(SlotTableKt.IsEnabledMessageCompanion(iArr, p0) >> 29)];
        }
        return Composer.Companion.ColorUtils;
    }

    public final Object Messages_gKt(int p0) {
        if (p0 >= this.WakelockPlusApiCompanion) {
            p0 += this.ToggleMessage;
        }
        if (SlotTableKt.ToggleMessageCompanion(this.ToggleMessageCompanion, p0)) {
            return this.CoroutineDebuggingKt[SlotTableKt.WakelockPlusApiCompanioncodec2(this.ToggleMessageCompanion, p0)];
        }
        return null;
    }

    public final int WakelockPlusApiCompanion(int p0) {
        int[] iArr = this.ToggleMessageCompanion;
        if (p0 >= this.WakelockPlusApiCompanion) {
            p0 += this.ToggleMessage;
        }
        return SlotTableKt.WakelockPlusApi(iArr, p0);
    }

    public final boolean WakelockPlusApi(int p0) {
        int[] iArr = this.ToggleMessageCompanion;
        if (p0 >= this.WakelockPlusApiCompanion) {
            p0 += this.ToggleMessage;
        }
        return SlotTableKt.Messages_gKt(iArr, p0);
    }

    public final Object WakelockPlusApiCompanionExternalSyntheticLambda0(int p0) {
        if (p0 >= this.WakelockPlusApiCompanion) {
            p0 += this.ToggleMessage;
        }
        if (!SlotTableKt.Messages_gKt(this.ToggleMessageCompanion, p0)) {
            return null;
        }
        Object[] objArr = this.CoroutineDebuggingKt;
        int iIsEnabledMessage = IsEnabledMessage(this.ToggleMessageCompanion, p0);
        if (iIsEnabledMessage >= this.ICustomTabsCallback) {
            iIsEnabledMessage += this._BOUNDARY;
        }
        return objArr[iIsEnabledMessage];
    }

    public final int WakelockPlusApiCompanionExternalSyntheticLambda1(int p0) {
        int[] iArr = this.ToggleMessageCompanion;
        if (p0 >= this.WakelockPlusApiCompanion) {
            p0 += this.ToggleMessage;
        }
        return SlotTableKt.WakelockPlusApiCompanionExternalSyntheticLambda0(iArr, p0);
    }

    public final Object IsEnabledMessage(int p0, int p1, Object p2) {
        int iColorUtilsCompanion = ColorUtilsCompanion(this.ToggleMessageCompanion, p0 >= this.WakelockPlusApiCompanion ? this.ToggleMessage + p0 : p0);
        int[] iArr = this.ToggleMessageCompanion;
        int i = p0 + 1;
        if (i >= this.WakelockPlusApiCompanion) {
            i += this.ToggleMessage;
        }
        int iIsEnabledMessage = IsEnabledMessage(iArr, i);
        int i2 = iColorUtilsCompanion + p1;
        if (i2 < iColorUtilsCompanion || i2 >= iIsEnabledMessage) {
            StringBuilder sb = new StringBuilder("Write to an invalid slot index ");
            sb.append(p1);
            sb.append(" for group ");
            sb.append(p0);
            ComposerKt.IsEnabledMessage(sb.toString().toString());
            throw new KotlinNothingValueException();
        }
        if (i2 >= this.ICustomTabsCallback) {
            i2 += this._BOUNDARY;
        }
        Object[] objArr = this.CoroutineDebuggingKt;
        Object obj = objArr[i2];
        objArr[i2] = p2;
        return obj;
    }

    public final void ColorUtils(Object p0) {
        int i = this.IsEnabledMessageCompanion;
        if (i > this.Messages_gKt) {
            ComposerKt.IsEnabledMessage("Writing to an invalid slot".toString());
            throw new KotlinNothingValueException();
        }
        Object[] objArr = this.CoroutineDebuggingKt;
        int i2 = i - 1;
        if (i2 >= this.ICustomTabsCallback) {
            i2 += this._BOUNDARY;
        }
        objArr[i2] = p0;
    }

    public final int ToggleMessage() {
        int i = this.IsEnabledMessage;
        int i2 = i >= this.WakelockPlusApiCompanion ? this.ToggleMessage + i : i;
        int iWakelockPlusApi = i + SlotTableKt.WakelockPlusApi(this.ToggleMessageCompanion, i2);
        this.IsEnabledMessage = iWakelockPlusApi;
        int[] iArr = this.ToggleMessageCompanion;
        if (iWakelockPlusApi >= this.WakelockPlusApiCompanion) {
            iWakelockPlusApi += this.ToggleMessage;
        }
        this.IsEnabledMessageCompanion = IsEnabledMessage(iArr, iWakelockPlusApi);
        if (SlotTableKt.Messages_gKt(this.ToggleMessageCompanion, i2)) {
            return 1;
        }
        return SlotTableKt.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ToggleMessageCompanion, i2);
    }

    public final void Messages_gKt() {
        int i = this.ColorUtilsCompanion;
        this.IsEnabledMessage = i;
        int[] iArr = this.ToggleMessageCompanion;
        if (i >= this.WakelockPlusApiCompanion) {
            i += this.ToggleMessage;
        }
        this.IsEnabledMessageCompanion = IsEnabledMessage(iArr, i);
    }

    public final void ArtificialStackFrames() {
        if (this.WakelockPlusApiCodec == 0) {
            ColorUtilsCompanion(0, Composer.Companion.ColorUtils, false, Composer.Companion.ColorUtils);
        } else {
            ComposerKt.IsEnabledMessage("Key must be supplied when inserting".toString());
            throw new KotlinNothingValueException();
        }
    }

    public final void IsEnabledMessageCompanion(Object p0) {
        int i = this.IsEnabledMessage;
        if (i >= this.WakelockPlusApiCompanion) {
            i += this.ToggleMessage;
        }
        if (SlotTableKt.ToggleMessage(this.ToggleMessageCompanion, i)) {
            Object[] objArr = this.CoroutineDebuggingKt;
            int[] iArr = this.ToggleMessageCompanion;
            int iIsEnabledMessage = IsEnabledMessage(iArr, i) + SlotTableKt.ColorUtils(SlotTableKt.IsEnabledMessageCompanion(iArr, i) >> 29);
            if (iIsEnabledMessage >= this.ICustomTabsCallback) {
                iIsEnabledMessage += this._BOUNDARY;
            }
            objArr[iIsEnabledMessage] = p0;
            return;
        }
        ComposerKt.IsEnabledMessage("Updating the data of a group that was not created with a data slot".toString());
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.compose.runtime.GroupSourceInformation _CREATION(int r6) {
        /*
            r5 = this;
            java.util.HashMap<androidx.compose.runtime.Anchor, androidx.compose.runtime.GroupSourceInformation> r0 = r5._CREATION
            r1 = 0
            if (r0 == 0) goto L26
            if (r6 < 0) goto L1c
            int[] r2 = r5.ToggleMessageCompanion
            int r3 = r2.length
            int r3 = r3 / 5
            int r4 = r5.ToggleMessage
            int r3 = r3 - r4
            if (r6 >= r3) goto L1c
            java.util.ArrayList<androidx.compose.runtime.Anchor> r3 = r5.ColorUtils
            int r2 = r2.length
            int r2 = r2 / 5
            int r2 = r2 - r4
            androidx.compose.runtime.Anchor r6 = androidx.compose.runtime.SlotTableKt.IsEnabledMessage(r3, r6, r2)
            goto L1d
        L1c:
            r6 = r1
        L1d:
            if (r6 == 0) goto L26
            java.lang.Object r6 = r0.get(r6)
            r1 = r6
            androidx.compose.runtime.GroupSourceInformation r1 = (androidx.compose.runtime.GroupSourceInformation) r1
        L26:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.SlotWriter._CREATION(int):androidx.compose.runtime.GroupSourceInformation");
    }

    public final Anchor IsEnabledMessage(int p0) {
        ArrayList<Anchor> arrayList = this.ColorUtils;
        int iColorUtilsCompanion = SlotTableKt.ColorUtilsCompanion((ArrayList<Anchor>) arrayList, p0, (this.ToggleMessageCompanion.length / 5) - this.ToggleMessage);
        if (iColorUtilsCompanion < 0) {
            if (p0 > this.WakelockPlusApiCompanion) {
                p0 = -(((this.ToggleMessageCompanion.length / 5) - this.ToggleMessage) - p0);
            }
            Anchor anchor = new Anchor(p0);
            arrayList.add(-(iColorUtilsCompanion + 1), anchor);
            return anchor;
        }
        return arrayList.get(iColorUtilsCompanion);
    }

    public final boolean ToggleMessage(int p0) {
        int i = this.WakelockPlusApiCompanioncodec2;
        return (p0 > i && p0 < this.ColorUtilsCompanion) || (i == 0 && p0 == 0);
    }

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
    public final SlotTable getICustomTabsCallback_Parcel() {
        return this.ICustomTabsCallback_Parcel;
    }
}
