package androidx.compose.foundation.text2.input.internal;

import androidx.compose.foundation.text.TextDelegate;
import androidx.compose.foundation.text2.input.TextFieldCharSequence;
import androidx.compose.foundation.text2.input.internal.TextFieldLayoutStateCache;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.runtime.snapshots.StateObject;
import androidx.compose.runtime.snapshots.StateRecord;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003:\u0003\u001d\u001e\u001fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0013R/\u0010\u0011\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\b8C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017\"\u0004\b\u0014\u0010\u0018R/\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00068C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010\u0016\u001a\u0004\b\n\u0010\u0019\"\u0004\b\u0015\u0010\u001aR\u0016\u0010\n\u001a\u00020\u001b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001c"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/TextFieldLayoutStateCache;", "Landroidx/compose/runtime/State;", "Landroidx/compose/ui/text/TextLayoutResult;", "Landroidx/compose/runtime/snapshots/StateObject;", "<init>", "()V", "Landroidx/compose/foundation/text2/input/internal/TextFieldLayoutStateCache$NonMeasureInputs;", "p0", "Landroidx/compose/foundation/text2/input/internal/TextFieldLayoutStateCache$MeasureInputs;", "p1", "ColorUtils", "(Landroidx/compose/foundation/text2/input/internal/TextFieldLayoutStateCache$NonMeasureInputs;Landroidx/compose/foundation/text2/input/internal/TextFieldLayoutStateCache$MeasureInputs;)Landroidx/compose/ui/text/TextLayoutResult;", "Landroidx/compose/runtime/snapshots/StateRecord;", "p2", "IsEnabledMessageCompanion", "(Landroidx/compose/runtime/snapshots/StateRecord;Landroidx/compose/runtime/snapshots/StateRecord;Landroidx/compose/runtime/snapshots/StateRecord;)Landroidx/compose/runtime/snapshots/StateRecord;", "", "FlutterError", "(Landroidx/compose/runtime/snapshots/StateRecord;)V", "()Landroidx/compose/runtime/snapshots/StateRecord;", "IsEnabledMessage", "ColorUtilsCompanion", "Landroidx/compose/runtime/MutableState;", "()Landroidx/compose/foundation/text2/input/internal/TextFieldLayoutStateCache$MeasureInputs;", "(Landroidx/compose/foundation/text2/input/internal/TextFieldLayoutStateCache$MeasureInputs;)V", "()Landroidx/compose/foundation/text2/input/internal/TextFieldLayoutStateCache$NonMeasureInputs;", "(Landroidx/compose/foundation/text2/input/internal/TextFieldLayoutStateCache$NonMeasureInputs;)V", "Landroidx/compose/foundation/text2/input/internal/TextFieldLayoutStateCache$CacheRecord;", "Landroidx/compose/foundation/text2/input/internal/TextFieldLayoutStateCache$CacheRecord;", "CacheRecord", "MeasureInputs", "NonMeasureInputs"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextFieldLayoutStateCache implements State<TextLayoutResult>, StateObject {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final MutableState FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MutableState IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private CacheRecord ColorUtils;

    @Override // androidx.compose.runtime.snapshots.StateObject
    public final StateRecord IsEnabledMessageCompanion(StateRecord p0, StateRecord p1, StateRecord p2) {
        return p2;
    }

    public TextFieldLayoutStateCache() {
        NonMeasureInputs.Companion companion = NonMeasureInputs.INSTANCE;
        this.IsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion((Object) null, NonMeasureInputs.Companion.ColorUtilsCompanion());
        MeasureInputs.Companion companion2 = MeasureInputs.INSTANCE;
        this.FlutterError = SnapshotStateKt.IsEnabledMessageCompanion((Object) null, MeasureInputs.Companion.ColorUtilsCompanion());
        this.ColorUtils = new CacheRecord();
    }

    /* JADX WARN: Multi-variable type inference failed */
    final NonMeasureInputs ColorUtils() {
        return (NonMeasureInputs) this.IsEnabledMessageCompanion.getIsEnabledMessage();
    }

    /* JADX WARN: Multi-variable type inference failed */
    final MeasureInputs ColorUtilsCompanion() {
        return (MeasureInputs) this.FlutterError.getIsEnabledMessage();
    }

    final TextLayoutResult ColorUtils(NonMeasureInputs p0, MeasureInputs p1) {
        CharSequence charSequence;
        TextStyle colorUtilsCompanion;
        TextFieldCharSequence textFieldCharSequenceColorUtils = p0.getIsEnabledMessageCompanion().ColorUtils();
        CacheRecord cacheRecord = (CacheRecord) SnapshotKt.FlutterError(this.ColorUtils);
        TextLayoutResult textLayoutResult = cacheRecord.Messages_gKt;
        if (textLayoutResult != null && (charSequence = cacheRecord.WakelockPlusApiCompanion) != null && StringsKt.contentEquals(charSequence, textFieldCharSequenceColorUtils) && cacheRecord.ToggleMessage == p0.getFlutterError() && cacheRecord.WakelockPlusApi == p0.getColorUtils() && cacheRecord.ColorUtilsCompanion == p1.getToggleMessageCompanion() && cacheRecord.IsEnabledMessage == p1.getFlutterError().getColorUtilsCompanion() && cacheRecord.IsEnabledMessageCompanion == p1.getFlutterError().getIsEnabledMessage() && Constraints.IsEnabledMessage(cacheRecord.ColorUtils, p1.getColorUtilsCompanion()) && Intrinsics.areEqual(cacheRecord.FlutterError, p1.getIsEnabledMessageCompanion())) {
            if (Intrinsics.areEqual(cacheRecord.ToggleMessageCompanion, p0.getColorUtilsCompanion())) {
                return textLayoutResult;
            }
            TextStyle textStyle = cacheRecord.ToggleMessageCompanion;
            if (textStyle != null && (textStyle == (colorUtilsCompanion = p0.getColorUtilsCompanion()) || textStyle.ColorUtils.ColorUtils(colorUtilsCompanion.ColorUtils))) {
                return TextLayoutResult.ColorUtils(textLayoutResult, new TextLayoutInput(textLayoutResult.getIsEnabledMessageCompanion().getWakelockPlusApiCodec(), p0.getColorUtilsCompanion(), textLayoutResult.getIsEnabledMessageCompanion().WakelockPlusApi(), textLayoutResult.getIsEnabledMessageCompanion().getWakelockPlusApiCompanion(), textLayoutResult.getIsEnabledMessageCompanion().getToggleMessage(), textLayoutResult.getIsEnabledMessageCompanion().getMessages_gKt(), textLayoutResult.getIsEnabledMessageCompanion().getColorUtilsCompanion(), textLayoutResult.getIsEnabledMessageCompanion().getColorUtils(), textLayoutResult.getIsEnabledMessageCompanion().getIsEnabledMessage(), textLayoutResult.getIsEnabledMessageCompanion().getFlutterError(), (DefaultConstructorMarker) null));
            }
        }
        TextLayoutResult textLayoutResultFlutterError = new TextDelegate(new AnnotatedString(textFieldCharSequenceColorUtils.toString(), null, null, 6, null), p0.getColorUtilsCompanion(), 0, 0, p0.getColorUtils(), 0, p1.getFlutterError(), p1.getIsEnabledMessageCompanion(), CollectionsKt.emptyList(), 44, null).FlutterError(p1.getColorUtilsCompanion(), p1.getToggleMessageCompanion(), textLayoutResult);
        if (!Intrinsics.areEqual(textLayoutResultFlutterError, textLayoutResult)) {
            Snapshot.Companion companion = Snapshot.INSTANCE;
            Snapshot snapshotIsEnabledMessageCompanion = Snapshot.Companion.IsEnabledMessageCompanion();
            if (!snapshotIsEnabledMessageCompanion.WakelockPlusApiCompanioncodec2()) {
                CacheRecord cacheRecord2 = this.ColorUtils;
                synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                    CacheRecord cacheRecord3 = (CacheRecord) SnapshotKt.ColorUtils(cacheRecord2, this, snapshotIsEnabledMessageCompanion);
                    cacheRecord3.WakelockPlusApiCompanion = textFieldCharSequenceColorUtils;
                    cacheRecord3.ToggleMessage = p0.getFlutterError();
                    cacheRecord3.WakelockPlusApi = p0.getColorUtils();
                    cacheRecord3.ToggleMessageCompanion = p0.getColorUtilsCompanion();
                    cacheRecord3.ColorUtilsCompanion = p1.getToggleMessageCompanion();
                    cacheRecord3.IsEnabledMessage = p1.getColorUtils();
                    cacheRecord3.IsEnabledMessageCompanion = p1.getIsEnabledMessage();
                    cacheRecord3.ColorUtils = p1.getColorUtilsCompanion();
                    cacheRecord3.FlutterError = p1.getIsEnabledMessageCompanion();
                    cacheRecord3.Messages_gKt = textLayoutResultFlutterError;
                    Unit unit = Unit.INSTANCE;
                }
                SnapshotKt.ColorUtilsCompanion(snapshotIsEnabledMessageCompanion, this);
            }
        }
        return textLayoutResultFlutterError;
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    /* JADX INFO: renamed from: FlutterError */
    public final StateRecord getIsEnabledMessage() {
        return this.ColorUtils;
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public final void FlutterError(StateRecord p0) {
        Intrinsics.checkNotNull(p0, "");
        this.ColorUtils = (CacheRecord) p0;
    }

    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0019\u0010\u000f\u001a\u00020\r8\u0007@\u0007X\u0086\fø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0006\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\u00108\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00138\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0014\u001a\u00020\u00108\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\b\u0010\u0012R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00168\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00020\u001c8\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0018\u0010\u001d\u001a\u0004\u0018\u00010!8\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u001b\u0010\"R\u0018\u0010\u0019\u001a\u0004\u0018\u00010#8\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u001f\u0010$\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/TextFieldLayoutStateCache$CacheRecord;", "Landroidx/compose/runtime/snapshots/StateRecord;", "<init>", "()V", "p0", "", "FlutterError", "(Landroidx/compose/runtime/snapshots/StateRecord;)V", "ColorUtilsCompanion", "()Landroidx/compose/runtime/snapshots/StateRecord;", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/unit/Constraints;", "J", "ColorUtils", "", "IsEnabledMessage", CoreConstants.Wrapper.Type.FLUTTER, "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "Landroidx/compose/ui/unit/LayoutDirection;", "Landroidx/compose/ui/unit/LayoutDirection;", "Landroidx/compose/ui/text/TextLayoutResult;", "WakelockPlusApiCompanion", "Landroidx/compose/ui/text/TextLayoutResult;", "Messages_gKt", "", "ToggleMessageCompanion", "Z", "ToggleMessage", "WakelockPlusApi", "Landroidx/compose/ui/text/TextStyle;", "Landroidx/compose/ui/text/TextStyle;", "", "Ljava/lang/CharSequence;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class CacheRecord extends StateRecord {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        LayoutDirection ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        FontFamily.Resolver FlutterError;

        /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
        TextStyle ToggleMessageCompanion;

        /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
        CharSequence WakelockPlusApiCompanion;

        /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
        boolean ToggleMessage;
        boolean WakelockPlusApi;

        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
        TextLayoutResult Messages_gKt;
        float IsEnabledMessage = Float.NaN;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        float IsEnabledMessageCompanion = Float.NaN;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        long ColorUtils = ConstraintsKt.IsEnabledMessage(0, 0, 15);

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public final StateRecord ColorUtilsCompanion() {
            return new CacheRecord();
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public final void FlutterError(StateRecord p0) {
            Intrinsics.checkNotNull(p0, "");
            CacheRecord cacheRecord = (CacheRecord) p0;
            this.WakelockPlusApiCompanion = cacheRecord.WakelockPlusApiCompanion;
            this.ToggleMessageCompanion = cacheRecord.ToggleMessageCompanion;
            this.ToggleMessage = cacheRecord.ToggleMessage;
            this.WakelockPlusApi = cacheRecord.WakelockPlusApi;
            this.IsEnabledMessage = cacheRecord.IsEnabledMessage;
            this.IsEnabledMessageCompanion = cacheRecord.IsEnabledMessageCompanion;
            this.ColorUtilsCompanion = cacheRecord.ColorUtilsCompanion;
            this.FlutterError = cacheRecord.FlutterError;
            this.ColorUtils = cacheRecord.ColorUtils;
            this.Messages_gKt = cacheRecord.Messages_gKt;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("CacheRecord(visualText=");
            sb.append((Object) this.WakelockPlusApiCompanion);
            sb.append(", textStyle=");
            sb.append(this.ToggleMessageCompanion);
            sb.append(", singleLine=");
            sb.append(this.ToggleMessage);
            sb.append(", softWrap=");
            sb.append(this.WakelockPlusApi);
            sb.append(", densityValue=");
            sb.append(this.IsEnabledMessage);
            sb.append(", fontScale=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(", layoutDirection=");
            sb.append(this.ColorUtilsCompanion);
            sb.append(", fontFamilyResolver=");
            sb.append(this.FlutterError);
            sb.append(", constraints=");
            sb.append((Object) Constraints.ArtificialStackFrames(this.ColorUtils));
            sb.append(", layoutResult=");
            sb.append(this.Messages_gKt);
            sb.append(')');
            return sb.toString();
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0002\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0010\u001a\u00020\u00068\u0007¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u000e\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u000e\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0014\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/TextFieldLayoutStateCache$NonMeasureInputs;", "", "Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;", "p0", "Landroidx/compose/ui/text/TextStyle;", "p1", "", "p2", "p3", "<init>", "(Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;Landroidx/compose/ui/text/TextStyle;ZZ)V", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Z", "FlutterError", "()Z", "IsEnabledMessageCompanion", "Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;", "ColorUtilsCompanion", "()Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;", "Landroidx/compose/ui/text/TextStyle;", "IsEnabledMessage", "()Landroidx/compose/ui/text/TextStyle;", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class NonMeasureInputs {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final SnapshotMutationPolicy<NonMeasureInputs> IsEnabledMessage = new SnapshotMutationPolicy<NonMeasureInputs>() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldLayoutStateCache$NonMeasureInputs$Companion$mutationPolicy$1
            @Override // androidx.compose.runtime.SnapshotMutationPolicy
            public final /* synthetic */ boolean ColorUtilsCompanion(TextFieldLayoutStateCache.NonMeasureInputs nonMeasureInputs, TextFieldLayoutStateCache.NonMeasureInputs nonMeasureInputs2) {
                TextFieldLayoutStateCache.NonMeasureInputs nonMeasureInputs3 = nonMeasureInputs;
                TextFieldLayoutStateCache.NonMeasureInputs nonMeasureInputs4 = nonMeasureInputs2;
                if (nonMeasureInputs3 == null || nonMeasureInputs4 == null) {
                    if ((nonMeasureInputs3 == null) ^ (nonMeasureInputs4 == null)) {
                        return false;
                    }
                } else if (nonMeasureInputs3.getIsEnabledMessageCompanion() != nonMeasureInputs4.getIsEnabledMessageCompanion() || !Intrinsics.areEqual(nonMeasureInputs3.getColorUtilsCompanion(), nonMeasureInputs4.getColorUtilsCompanion()) || nonMeasureInputs3.getFlutterError() != nonMeasureInputs4.getFlutterError() || nonMeasureInputs3.getColorUtils() != nonMeasureInputs4.getColorUtils()) {
                    return false;
                }
                return true;
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [androidx.compose.foundation.text2.input.internal.TextFieldLayoutStateCache$NonMeasureInputs, java.lang.Object] */
            @Override // androidx.compose.runtime.SnapshotMutationPolicy
            public final /* synthetic */ TextFieldLayoutStateCache.NonMeasureInputs ToggleMessageCompanion() {
                return SnapshotMutationPolicy.CC.IsEnabledMessage();
            }
        };

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final boolean FlutterError;
        private final TextStyle ColorUtilsCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final TransformedTextFieldState IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final boolean ColorUtils;

        public NonMeasureInputs(TransformedTextFieldState transformedTextFieldState, TextStyle textStyle, boolean z, boolean z2) {
            this.IsEnabledMessageCompanion = transformedTextFieldState;
            this.ColorUtilsCompanion = textStyle;
            this.FlutterError = z;
            this.ColorUtils = z2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("NonMeasureInputs(textFieldState=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(", textStyle=");
            sb.append(this.ColorUtilsCompanion);
            sb.append(", singleLine=");
            sb.append(this.FlutterError);
            sb.append(", softWrap=");
            sb.append(this.ColorUtils);
            sb.append(')');
            return sb.toString();
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/TextFieldLayoutStateCache$NonMeasureInputs$Companion;", "", "<init>", "()V", "Landroidx/compose/runtime/SnapshotMutationPolicy;", "Landroidx/compose/foundation/text2/input/internal/TextFieldLayoutStateCache$NonMeasureInputs;", "IsEnabledMessage", "Landroidx/compose/runtime/SnapshotMutationPolicy;", "ColorUtilsCompanion", "()Landroidx/compose/runtime/SnapshotMutationPolicy;", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public static SnapshotMutationPolicy<NonMeasureInputs> ColorUtilsCompanion() {
                return NonMeasureInputs.IsEnabledMessage;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final TextStyle getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
        public final TransformedTextFieldState getIsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion;
        }

        /* JADX INFO: renamed from: ColorUtils, reason: from getter */
        public final boolean getColorUtils() {
            return this.ColorUtils;
        }

        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final boolean getFlutterError() {
            return this.FlutterError;
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\f\b\u0002\u0018\u0000 #2\u00020\u0001:\u0001#B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\b8\u0007ø\u0001\u0000¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u000f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u000f\u0010\u0016R\u001a\u0010\u0011\u001a\u00020\u00178\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0019\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u001b\u001a\u0004\b\u0014\u0010\u001cR\u001a\u0010\u0014\u001a\u00020\u00178\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001aR\u001a\u0010\u001f\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/TextFieldLayoutStateCache$MeasureInputs;", "", "Landroidx/compose/ui/unit/Density;", "p0", "Landroidx/compose/ui/unit/LayoutDirection;", "p1", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "p2", "Landroidx/compose/ui/unit/Constraints;", "p3", "<init>", "(Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/text/font/FontFamily$Resolver;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "FlutterError", "J", "ColorUtils", "()J", "ColorUtilsCompanion", "IsEnabledMessage", "Landroidx/compose/ui/unit/Density;", "()Landroidx/compose/ui/unit/Density;", "", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessageCompanion", "()F", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "()Landroidx/compose/ui/text/font/FontFamily$Resolver;", "Messages_gKt", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "Landroidx/compose/ui/unit/LayoutDirection;", "WakelockPlusApi", "()Landroidx/compose/ui/unit/LayoutDirection;", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class MeasureInputs {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final SnapshotMutationPolicy<MeasureInputs> IsEnabledMessageCompanion = new SnapshotMutationPolicy<MeasureInputs>() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldLayoutStateCache$MeasureInputs$Companion$mutationPolicy$1
            @Override // androidx.compose.runtime.SnapshotMutationPolicy
            public final /* synthetic */ boolean ColorUtilsCompanion(TextFieldLayoutStateCache.MeasureInputs measureInputs, TextFieldLayoutStateCache.MeasureInputs measureInputs2) {
                TextFieldLayoutStateCache.MeasureInputs measureInputs3 = measureInputs;
                TextFieldLayoutStateCache.MeasureInputs measureInputs4 = measureInputs2;
                if (measureInputs3 == null || measureInputs4 == null) {
                    if ((measureInputs3 == null) ^ (measureInputs4 == null)) {
                        return false;
                    }
                } else if (measureInputs3.getColorUtils() != measureInputs4.getColorUtils() || measureInputs3.getIsEnabledMessage() != measureInputs4.getIsEnabledMessage() || measureInputs3.getToggleMessageCompanion() != measureInputs4.getToggleMessageCompanion() || !Intrinsics.areEqual(measureInputs3.getIsEnabledMessageCompanion(), measureInputs4.getIsEnabledMessageCompanion()) || !Constraints.IsEnabledMessage(measureInputs3.getColorUtilsCompanion(), measureInputs4.getColorUtilsCompanion())) {
                    return false;
                }
                return true;
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [androidx.compose.foundation.text2.input.internal.TextFieldLayoutStateCache$MeasureInputs, java.lang.Object] */
            @Override // androidx.compose.runtime.SnapshotMutationPolicy
            public final /* synthetic */ TextFieldLayoutStateCache.MeasureInputs ToggleMessageCompanion() {
                return SnapshotMutationPolicy.CC.IsEnabledMessage();
            }
        };

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final FontFamily.Resolver IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final float ColorUtils;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final long ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final Density FlutterError;

        /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
        private final float IsEnabledMessage;
        private final LayoutDirection ToggleMessageCompanion;

        private MeasureInputs(Density density, LayoutDirection layoutDirection, FontFamily.Resolver resolver, long j) {
            this.FlutterError = density;
            this.ToggleMessageCompanion = layoutDirection;
            this.IsEnabledMessageCompanion = resolver;
            this.ColorUtilsCompanion = j;
            this.ColorUtils = density.getColorUtilsCompanion();
            this.IsEnabledMessage = density.getIsEnabledMessage();
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("MeasureInputs(density=");
            sb.append(this.FlutterError);
            sb.append(", densityValue=");
            sb.append(this.ColorUtils);
            sb.append(", fontScale=");
            sb.append(this.IsEnabledMessage);
            sb.append(", layoutDirection=");
            sb.append(this.ToggleMessageCompanion);
            sb.append(", fontFamilyResolver=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(", constraints=");
            sb.append((Object) Constraints.ArtificialStackFrames(this.ColorUtilsCompanion));
            sb.append(')');
            return sb.toString();
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/TextFieldLayoutStateCache$MeasureInputs$Companion;", "", "<init>", "()V", "Landroidx/compose/runtime/SnapshotMutationPolicy;", "Landroidx/compose/foundation/text2/input/internal/TextFieldLayoutStateCache$MeasureInputs;", "IsEnabledMessageCompanion", "Landroidx/compose/runtime/SnapshotMutationPolicy;", "ColorUtilsCompanion", "()Landroidx/compose/runtime/SnapshotMutationPolicy;"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public static SnapshotMutationPolicy<MeasureInputs> ColorUtilsCompanion() {
                return MeasureInputs.IsEnabledMessageCompanion;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
        public final LayoutDirection getToggleMessageCompanion() {
            return this.ToggleMessageCompanion;
        }

        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
        public final float getIsEnabledMessage() {
            return this.IsEnabledMessage;
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final FontFamily.Resolver getIsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion;
        }

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
        public final float getColorUtils() {
            return this.ColorUtils;
        }

        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final Density getFlutterError() {
            return this.FlutterError;
        }

        /* JADX INFO: renamed from: ColorUtils, reason: from getter */
        public final long getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }

        public /* synthetic */ MeasureInputs(Density density, LayoutDirection layoutDirection, FontFamily.Resolver resolver, long j, DefaultConstructorMarker defaultConstructorMarker) {
            this(density, layoutDirection, resolver, j);
        }
    }

    final void ColorUtilsCompanion(NonMeasureInputs nonMeasureInputs) {
        this.IsEnabledMessageCompanion.IsEnabledMessage(nonMeasureInputs);
    }

    final void IsEnabledMessage(MeasureInputs measureInputs) {
        this.FlutterError.IsEnabledMessage(measureInputs);
    }

    @Override // androidx.compose.runtime.State
    /* JADX INFO: renamed from: IsEnabledMessage */
    public final /* synthetic */ TextLayoutResult getIsEnabledMessage() {
        MeasureInputs measureInputsColorUtilsCompanion;
        NonMeasureInputs nonMeasureInputsColorUtils = ColorUtils();
        if (nonMeasureInputsColorUtils == null || (measureInputsColorUtilsCompanion = ColorUtilsCompanion()) == null) {
            return null;
        }
        return ColorUtils(nonMeasureInputsColorUtils, measureInputsColorUtilsCompanion);
    }
}
