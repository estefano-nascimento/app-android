package androidx.compose.runtime;

import androidx.compose.runtime.Composer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\b\u001a\u00020\n¢\u0006\u0004\b\b\u0010\u000bJ\u0013\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\u000bJ\r\u0010\u001a\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u000bJ\r\u0010\u001b\u001a\u00020\n¢\u0006\u0004\b\u001b\u0010\u000bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u001e\u0010\u000e\u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u001f8\u0007@BX\u0087\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010 R\u001e\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068\u0007@BX\u0087\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010!R\u001e\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068\u0007@BX\u0087\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010!R\u0016\u0010\u0016\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010!R\u0016\u0010\b\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\"\u0010!R\u0016\u0010\u001b\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\b\u0010!R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u00018G¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014R\u0014\u0010\u001a\u001a\u00020#8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010$R\u0014\u0010%\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010!R\u001e\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068\u0007@BX\u0087\u000e¢\u0006\u0006\n\u0004\b%\u0010!R\u001c\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010&8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010'R\u0014\u0010\"\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b)\u0010!R6\u0010.\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020+\u0018\u00010*j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020+\u0018\u0001`,8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010-R\u001a\u0010)\u001a\u00020\u00028\u0001X\u0081\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b\u0011\u00100"}, d2 = {"Landroidx/compose/runtime/SlotReader;", "", "Landroidx/compose/runtime/SlotTable;", "p0", "<init>", "(Landroidx/compose/runtime/SlotTable;)V", "", "Landroidx/compose/runtime/Anchor;", "IsEnabledMessage", "(I)Landroidx/compose/runtime/Anchor;", "", "()V", "", "Landroidx/compose/runtime/KeyInfo;", "FlutterError", "()Ljava/util/List;", "p1", "ColorUtils", "(II)Ljava/lang/Object;", "IsEnabledMessageCompanion", "()Ljava/lang/Object;", "(I)V", "ColorUtilsCompanion", "ToggleMessage", "()I", "Messages_gKt", "WakelockPlusApi", "WakelockPlusApiCompanion", "", "toString", "()Ljava/lang/String;", "", "Z", "I", "ArtificialStackFrames", "", "[I", "ToggleMessageCompanion", "", "[Ljava/lang/Object;", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCodec", "Ljava/util/HashMap;", "Landroidx/compose/runtime/GroupSourceInformation;", "Lkotlin/collections/IsEnabledMessage;", "Ljava/util/HashMap;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroidx/compose/runtime/SlotTable;", "()Landroidx/compose/runtime/SlotTable;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SlotReader {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public int ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    int ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    boolean FlutterError;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    HashMap<Anchor, GroupSourceInformation> WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    final Object[] WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    public int ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    public final int ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final int ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    public final int[] WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    final SlotTable WakelockPlusApiCodec;

    public SlotReader(SlotTable slotTable) {
        this.WakelockPlusApiCodec = slotTable;
        this.WakelockPlusApi = slotTable.IsEnabledMessage;
        int i = slotTable.IsEnabledMessageCompanion;
        this.ToggleMessageCompanion = i;
        this.WakelockPlusApiCompanioncodec2 = slotTable.ColorUtils;
        this.ArtificialStackFrames = slotTable.WakelockPlusApiCompanion;
        this.IsEnabledMessageCompanion = i;
        this.ToggleMessage = -1;
    }

    public final Object ColorUtils(int p0, int p1) {
        int iICustomTabsCallback = SlotTableKt.ICustomTabsCallback(this.WakelockPlusApi, p0);
        int i = p0 + 1;
        int i2 = iICustomTabsCallback + p1;
        if (i2 < (i < this.ToggleMessageCompanion ? SlotTableKt.IsEnabledMessage(this.WakelockPlusApi, i) : this.ArtificialStackFrames)) {
            return this.WakelockPlusApiCompanioncodec2[i2];
        }
        return Composer.Companion.ColorUtils;
    }

    public final Object IsEnabledMessageCompanion() {
        int i;
        if (this.WakelockPlusApiCompanion <= 0 && (i = this.ColorUtilsCompanion) < this.IsEnabledMessage) {
            Object[] objArr = this.WakelockPlusApiCompanioncodec2;
            this.ColorUtilsCompanion = i + 1;
            return objArr[i];
        }
        return Composer.Companion.ColorUtils;
    }

    public final void WakelockPlusApi() {
        GroupSourceInformation groupSourceInformation;
        if (this.WakelockPlusApiCompanion <= 0) {
            int i = this.ToggleMessage;
            int i2 = this.ColorUtils;
            if (SlotTableKt.ArtificialStackFrames(this.WakelockPlusApi, i2) != i) {
                throw new IllegalArgumentException("Invalid slot table detected".toString());
            }
            HashMap<Anchor, GroupSourceInformation> map = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (map != null && (groupSourceInformation = map.get(IsEnabledMessage(i))) != null) {
                groupSourceInformation.IsEnabledMessageCompanion(this.WakelockPlusApiCodec, i2);
            }
            this.ToggleMessage = i2;
            this.IsEnabledMessageCompanion = SlotTableKt.WakelockPlusApi(this.WakelockPlusApi, i2) + i2;
            int i3 = i2 + 1;
            this.ColorUtils = i3;
            this.ColorUtilsCompanion = SlotTableKt.ICustomTabsCallback(this.WakelockPlusApi, i2);
            this.IsEnabledMessage = i2 >= this.ToggleMessageCompanion + (-1) ? this.ArtificialStackFrames : SlotTableKt.IsEnabledMessage(this.WakelockPlusApi, i3);
        }
    }

    public final void WakelockPlusApiCompanion() {
        if (this.WakelockPlusApiCompanion <= 0) {
            if (!SlotTableKt.Messages_gKt(this.WakelockPlusApi, this.ColorUtils)) {
                throw new IllegalArgumentException("Expected a node group".toString());
            }
            WakelockPlusApi();
        }
    }

    public final int ToggleMessage() {
        if (this.WakelockPlusApiCompanion == 0) {
            int iWakelockPlusApiCompanionExternalSyntheticLambda0 = SlotTableKt.Messages_gKt(this.WakelockPlusApi, this.ColorUtils) ? 1 : SlotTableKt.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApi, this.ColorUtils);
            int i = this.ColorUtils;
            this.ColorUtils = i + SlotTableKt.WakelockPlusApi(this.WakelockPlusApi, i);
            return iWakelockPlusApiCompanionExternalSyntheticLambda0;
        }
        ComposerKt.IsEnabledMessage("Cannot skip while in an empty region".toString());
        throw new KotlinNothingValueException();
    }

    public final void IsEnabledMessageCompanion(int p0) {
        if (this.WakelockPlusApiCompanion == 0) {
            this.ColorUtils = p0;
            int iArtificialStackFrames = p0 < this.ToggleMessageCompanion ? SlotTableKt.ArtificialStackFrames(this.WakelockPlusApi, p0) : -1;
            this.ToggleMessage = iArtificialStackFrames;
            if (iArtificialStackFrames < 0) {
                this.IsEnabledMessageCompanion = this.ToggleMessageCompanion;
            } else {
                this.IsEnabledMessageCompanion = iArtificialStackFrames + SlotTableKt.WakelockPlusApi(this.WakelockPlusApi, iArtificialStackFrames);
            }
            this.ColorUtilsCompanion = 0;
            this.IsEnabledMessage = 0;
            return;
        }
        ComposerKt.IsEnabledMessage("Cannot reposition while in an empty region".toString());
        throw new KotlinNothingValueException();
    }

    public final void ColorUtilsCompanion(int p0) {
        int iWakelockPlusApi = SlotTableKt.WakelockPlusApi(this.WakelockPlusApi, p0) + p0;
        int i = this.ColorUtils;
        if (i >= p0 && i <= iWakelockPlusApi) {
            this.ToggleMessage = p0;
            this.IsEnabledMessageCompanion = iWakelockPlusApi;
            this.ColorUtilsCompanion = 0;
            this.IsEnabledMessage = 0;
            return;
        }
        StringBuilder sb = new StringBuilder("Index ");
        sb.append(p0);
        sb.append(" is not a parent of ");
        sb.append(i);
        ComposerKt.IsEnabledMessage(sb.toString().toString());
        throw new KotlinNothingValueException();
    }

    public final void IsEnabledMessage() {
        if (this.WakelockPlusApiCompanion == 0) {
            if (this.ColorUtils == this.IsEnabledMessageCompanion) {
                int iArtificialStackFrames = SlotTableKt.ArtificialStackFrames(this.WakelockPlusApi, this.ToggleMessage);
                this.ToggleMessage = iArtificialStackFrames;
                this.IsEnabledMessageCompanion = iArtificialStackFrames < 0 ? this.ToggleMessageCompanion : iArtificialStackFrames + SlotTableKt.WakelockPlusApi(this.WakelockPlusApi, iArtificialStackFrames);
                return;
            }
            ComposerKt.IsEnabledMessage("endGroup() not called at the end of a group".toString());
            throw new KotlinNothingValueException();
        }
    }

    public final List<KeyInfo> FlutterError() {
        ArrayList arrayList = new ArrayList();
        if (this.WakelockPlusApiCompanion > 0) {
            return arrayList;
        }
        int iWakelockPlusApi = this.ColorUtils;
        int i = 0;
        while (iWakelockPlusApi < this.IsEnabledMessageCompanion) {
            int iWakelockPlusApiCompanionExternalSyntheticLambda1 = SlotTableKt.WakelockPlusApiCompanionExternalSyntheticLambda1(this.WakelockPlusApi, iWakelockPlusApi);
            int[] iArr = this.WakelockPlusApi;
            arrayList.add(new KeyInfo(iWakelockPlusApiCompanionExternalSyntheticLambda1, SlotTableKt.ToggleMessageCompanion(iArr, iWakelockPlusApi) ? this.WakelockPlusApiCompanioncodec2[SlotTableKt.WakelockPlusApiCompanioncodec2(iArr, iWakelockPlusApi)] : null, iWakelockPlusApi, SlotTableKt.Messages_gKt(this.WakelockPlusApi, iWakelockPlusApi) ? 1 : SlotTableKt.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApi, iWakelockPlusApi), i));
            iWakelockPlusApi += SlotTableKt.WakelockPlusApi(this.WakelockPlusApi, iWakelockPlusApi);
            i++;
        }
        return arrayList;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SlotReader(current=");
        sb.append(this.ColorUtils);
        sb.append(", key=");
        int i = this.ColorUtils;
        sb.append(i < this.IsEnabledMessageCompanion ? SlotTableKt.WakelockPlusApiCompanionExternalSyntheticLambda1(this.WakelockPlusApi, i) : 0);
        sb.append(", parent=");
        sb.append(this.ToggleMessage);
        sb.append(", end=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(')');
        return sb.toString();
    }

    public final void Messages_gKt() {
        if (this.WakelockPlusApiCompanion == 0) {
            this.ColorUtils = this.IsEnabledMessageCompanion;
        } else {
            ComposerKt.IsEnabledMessage("Cannot skip the enclosing group while in an empty region".toString());
            throw new KotlinNothingValueException();
        }
    }

    public final Anchor IsEnabledMessage(int p0) {
        ArrayList<Anchor> arrayList = this.WakelockPlusApiCodec.ColorUtilsCompanion;
        int iColorUtilsCompanion = SlotTableKt.ColorUtilsCompanion((ArrayList<Anchor>) arrayList, p0, this.ToggleMessageCompanion);
        if (iColorUtilsCompanion < 0) {
            Anchor anchor = new Anchor(p0);
            arrayList.add(-(iColorUtilsCompanion + 1), anchor);
            return anchor;
        }
        return arrayList.get(iColorUtilsCompanion);
    }

    public final Object ColorUtilsCompanion() {
        int i = this.ColorUtils;
        if (i >= this.IsEnabledMessageCompanion) {
            return 0;
        }
        int[] iArr = this.WakelockPlusApi;
        if (!SlotTableKt.ToggleMessage(iArr, i)) {
            return Composer.Companion.ColorUtils;
        }
        return this.WakelockPlusApiCompanioncodec2[SlotTableKt.FlutterError(iArr, i)];
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final SlotTable getWakelockPlusApiCodec() {
        return this.WakelockPlusApiCodec;
    }
}
