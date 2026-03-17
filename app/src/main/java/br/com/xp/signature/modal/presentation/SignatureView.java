package br.com.xp.signature.modal.presentation;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import br.com.xp.components.bottomSheet.XPBottomSheetDialogFragment;
import br.com.xp.components.keyboard.model.Key;
import br.com.xp.components.keyboard.view.KeyboardListener;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xp.signature.R;
import br.com.xp.signature.forget.presentation.ForgotSignatureActivity;
import br.com.xp.signature.modal.data.SignatureAnalytics;
import br.com.xp.signature.modal.domain.SignatureContract;
import br.com.xp.xpviewcomponents.databinding.ElectronicSignatureBottomSheetBinding;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.BinarySearchSeeker;
import com.dynatrace.android.callback.Callback;
import com.jakewharton.rxbinding2.InitialValueObservable;
import com.jakewharton.rxbinding2.widget.RxTextView;
import io.reactivex.functions.Function;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 >2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001>B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\u000f2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0005J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u0017\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001b\u0010\u0005J!\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u001c2\b\u0010\t\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010\u0014\u001a\u00020\u00002\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0004\u0012\u00020\u000f0\u001f¢\u0006\u0004\b\u0014\u0010 J\u0017\u0010\"\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020!H\u0016¢\u0006\u0004\b$\u0010#R\u0016\u0010\u0017\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010%R,\u0010\u0014\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u001e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010)R\u001e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010)R\u001e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010)R\"\u0010+\u001a\u00020*8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00102\u001a\u0002018\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0018\u0010:\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001b\u00109R\u0014\u0010=\u001a\u0002088CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<"}, d2 = {"Lbr/com/xp/signature/modal/presentation/SignatureView;", "Lbr/com/xp/signature/modal/domain/SignatureContract$IView;", "Lbr/com/xp/components/bottomSheet/XPBottomSheetDialogFragment;", "Lbr/com/xp/components/keyboard/view/KeyboardListener;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "Lbr/com/xp/components/keyboard/model/Key;", "IsEnabledMessageCompanion", "(Ljava/util/List;)V", "ColorUtils", "FlutterError", "ColorUtilsCompanion", "", "(Ljava/lang/String;)V", "IsEnabledMessage", "Landroidx/fragment/app/FragmentManager;", "show", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "Lkotlin/Function1;", "(Lkotlin/jvm/functions/Function1;)Lbr/com/xp/signature/modal/presentation/SignatureView;", "Landroid/content/DialogInterface;", "onCancel", "(Landroid/content/DialogInterface;)V", "onDismiss", "Ljava/lang/String;", "ToggleMessageCompanion", "Lkotlin/jvm/functions/Function1;", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "Lbr/com/xp/signature/modal/presentation/SignaturePresenter;", "presenter", "Lbr/com/xp/signature/modal/presentation/SignaturePresenter;", "getPresenter", "()Lbr/com/xp/signature/modal/presentation/SignaturePresenter;", "setPresenter", "(Lbr/com/xp/signature/modal/presentation/SignaturePresenter;)V", "Lbr/com/xp/signature/modal/data/SignatureAnalytics;", "analytics", "Lbr/com/xp/signature/modal/data/SignatureAnalytics;", "getAnalytics", "()Lbr/com/xp/signature/modal/data/SignatureAnalytics;", "setAnalytics", "(Lbr/com/xp/signature/modal/data/SignatureAnalytics;)V", "Lbr/com/xp/xpviewcomponents/databinding/ElectronicSignatureBottomSheetBinding;", "Lbr/com/xp/xpviewcomponents/databinding/ElectronicSignatureBottomSheetBinding;", "Messages_gKt", "ToggleMessage", "()Lbr/com/xp/xpviewcomponents/databinding/ElectronicSignatureBottomSheetBinding;", "WakelockPlusApiCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SignatureView extends XPBottomSheetDialogFragment implements SignatureContract.IView, KeyboardListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;
    private static int WakelockPlusApiCompanion;
    private Function0<Unit> ColorUtils;
    private Function0<Unit> ColorUtilsCompanion;
    private String FlutterError = "";

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private ElectronicSignatureBottomSheetBinding Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Function0<Unit> IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private Function1<? super List<Key>, Unit> IsEnabledMessageCompanion;

    @Inject
    public SignatureAnalytics analytics;

    @Inject
    public SignaturePresenter presenter;

    public static /* synthetic */ Object ColorUtils(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i6;
        int i9 = ~(i7 | i8);
        int i10 = (~(i7 | i5)) | i9 | (~(i8 | i5));
        int i11 = ~i5;
        int i12 = (~(i8 | i11)) | i9;
        int i13 = (~(i11 | i7)) | i6;
        int i14 = i + i6 + i4 + ((-700610695) * i2) + ((-1151578525) * i3);
        int i15 = i14 * i14;
        int i16 = (1165304685 * i) + 1030029312 + ((-1366800679) * i6) + (i10 * (-1762861932)) + (i12 * (-1762861932)) + ((-1762861932) * i13) + ((-597557248) * i4) + ((-665714688) * i2) + (367394816 * i3) + (374145024 * i15);
        int i17 = ((i * 323709325) - 650539883) + (i6 * 323709049) + (i10 * 276) + (i12 * 276) + (i13 * 276) + (i4 * 323709601) + (i2 * (-499299047)) + (i3 * 1568885315) + (i15 * (-395509760));
        int i18 = i16 + (i17 * i17 * (-772603904));
        return i18 != 1 ? i18 != 2 ? i18 != 3 ? IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr) : FlutterError(objArr) : IsEnabledMessageCompanion(objArr);
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/signature/modal/presentation/SignatureView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0029, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (r2 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if (r2 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        r1 = r1 + 63;
        br.com.xp.signature.modal.presentation.SignatureView.WakelockPlusApiCompanion = r1 % 128;
        r1 = r1 % 2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xp.signature.modal.presentation.SignaturePresenter getPresenter() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.signature.modal.presentation.SignatureView.ToggleMessage
            int r2 = r1 + 95
            int r3 = r2 % 128
            br.com.xp.signature.modal.presentation.SignatureView.WakelockPlusApiCompanion = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L17
            br.com.xp.signature.modal.presentation.SignaturePresenter r2 = r4.presenter
            r3 = 14
            int r3 = r3 / 0
            if (r2 == 0) goto L23
            goto L1b
        L17:
            br.com.xp.signature.modal.presentation.SignaturePresenter r2 = r4.presenter
            if (r2 == 0) goto L23
        L1b:
            int r1 = r1 + 63
            int r3 = r1 % 128
            br.com.xp.signature.modal.presentation.SignatureView.WakelockPlusApiCompanion = r3
            int r1 = r1 % r0
            return r2
        L23:
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.signature.modal.presentation.SignatureView.getPresenter():br.com.xp.signature.modal.presentation.SignaturePresenter");
    }

    public final SignatureAnalytics getAnalytics() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 89;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        SignatureAnalytics signatureAnalytics = this.analytics;
        if (signatureAnalytics != null) {
            return signatureAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = WakelockPlusApiCompanion + 53;
        ToggleMessage = i4 % 128;
        Object obj = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        SignatureView signatureView = (SignatureView) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 103;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNull(signatureView.Messages_gKt);
            throw null;
        }
        ElectronicSignatureBottomSheetBinding electronicSignatureBottomSheetBinding = signatureView.Messages_gKt;
        Intrinsics.checkNotNull(electronicSignatureBottomSheetBinding);
        return electronicSignatureBottomSheetBinding;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 7;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.Messages_gKt = ElectronicSignatureBottomSheetBinding.ColorUtils(getLayoutInflater());
            ConstraintLayout constraintLayoutColorUtils = ((ElectronicSignatureBottomSheetBinding) ColorUtils(-1388620826, BinarySearchSeeker.ColorUtils(), new Object[]{this}, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), 1388620828)).ColorUtils();
            Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtils, "");
            return constraintLayoutColorUtils;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.Messages_gKt = ElectronicSignatureBottomSheetBinding.ColorUtils(getLayoutInflater());
        ConstraintLayout constraintLayoutColorUtils2 = ((ElectronicSignatureBottomSheetBinding) ColorUtils(-1388620826, BinarySearchSeeker.ColorUtils(), new Object[]{this}, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), 1388620828)).ColorUtils();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtils2, "");
        int i3 = 80 / 0;
        return constraintLayoutColorUtils2;
    }

    private static final Unit ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 105;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Unit) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    private static final Unit ColorUtilsCompanion(SignatureView signatureView, CharSequence charSequence) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 23;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(signatureView, "");
        Intrinsics.checkNotNullParameter(charSequence, "");
        ((ElectronicSignatureBottomSheetBinding) ColorUtils(-1388620826, BinarySearchSeeker.ColorUtils(), new Object[]{signatureView}, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), 1388620828)).IsEnabledMessageCompanion.setEnabled(KotlinExtensionsKt.FlutterError(charSequence));
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 97;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0070 A[PHI: r1 r2
      0x0070: PHI (r1v8 java.util.List<br.com.xp.components.keyboard.model.Key>) = 
      (r1v7 java.util.List<br.com.xp.components.keyboard.model.Key>)
      (r1v16 java.util.List<br.com.xp.components.keyboard.model.Key>)
     binds: [B:8:0x006e, B:5:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x0070: PHI (r2v3 kotlin.jvm.functions.Function1<? super java.util.List<br.com.xp.components.keyboard.model.Key>, kotlin.Unit>) = 
      (r2v2 kotlin.jvm.functions.Function1<? super java.util.List<br.com.xp.components.keyboard.model.Key>, kotlin.Unit>)
      (r2v4 kotlin.jvm.functions.Function1<? super java.util.List<br.com.xp.components.keyboard.model.Key>, kotlin.Unit>)
     binds: [B:8:0x006e, B:5:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void IsEnabledMessageCompanion(br.com.xp.signature.modal.presentation.SignatureView r12) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.signature.modal.presentation.SignatureView.ToggleMessage
            int r1 = r1 + 75
            int r2 = r1 % 128
            br.com.xp.signature.modal.presentation.SignatureView.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            r2 = 1
            java.lang.String r3 = ""
            r4 = 0
            if (r1 == 0) goto L43
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r3)
            java.lang.Object[] r7 = new java.lang.Object[r2]
            r7[r4] = r12
            int r10 = com.appsamurai.storyly.exoplayer2.extractor.extractor.BinarySearchSeeker.ColorUtils()
            int r9 = com.appsamurai.storyly.exoplayer2.extractor.extractor.BinarySearchSeeker.ColorUtils()
            int r6 = com.appsamurai.storyly.exoplayer2.extractor.extractor.BinarySearchSeeker.ColorUtils()
            int r8 = com.appsamurai.storyly.exoplayer2.extractor.extractor.BinarySearchSeeker.ColorUtils()
            r5 = -1388620826(0xffffffffad3b53e6, float:-1.06483485E-11)
            r11 = 1388620828(0x52c4ac1c, float:4.2235055E11)
            java.lang.Object r1 = ColorUtils(r5, r6, r7, r8, r9, r10, r11)
            br.com.xp.xpviewcomponents.databinding.ElectronicSignatureBottomSheetBinding r1 = (br.com.xp.xpviewcomponents.databinding.ElectronicSignatureBottomSheetBinding) r1
            br.com.xp.components.keyboard.view.KeyboardView r1 = r1.FlutterError
            java.util.List r1 = r1.IsEnabledMessage()
            kotlin.jvm.functions.Function1<? super java.util.List<br.com.xp.components.keyboard.model.Key>, kotlin.Unit> r2 = r12.IsEnabledMessageCompanion
            r3 = 65
            int r3 = r3 / r4
            if (r2 == 0) goto L76
            goto L70
        L43:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r3)
            java.lang.Object[] r6 = new java.lang.Object[r2]
            r6[r4] = r12
            int r9 = com.appsamurai.storyly.exoplayer2.extractor.extractor.BinarySearchSeeker.ColorUtils()
            int r8 = com.appsamurai.storyly.exoplayer2.extractor.extractor.BinarySearchSeeker.ColorUtils()
            int r5 = com.appsamurai.storyly.exoplayer2.extractor.extractor.BinarySearchSeeker.ColorUtils()
            int r7 = com.appsamurai.storyly.exoplayer2.extractor.extractor.BinarySearchSeeker.ColorUtils()
            r4 = -1388620826(0xffffffffad3b53e6, float:-1.06483485E-11)
            r10 = 1388620828(0x52c4ac1c, float:4.2235055E11)
            java.lang.Object r1 = ColorUtils(r4, r5, r6, r7, r8, r9, r10)
            br.com.xp.xpviewcomponents.databinding.ElectronicSignatureBottomSheetBinding r1 = (br.com.xp.xpviewcomponents.databinding.ElectronicSignatureBottomSheetBinding) r1
            br.com.xp.components.keyboard.view.KeyboardView r1 = r1.FlutterError
            java.util.List r1 = r1.IsEnabledMessage()
            kotlin.jvm.functions.Function1<? super java.util.List<br.com.xp.components.keyboard.model.Key>, kotlin.Unit> r2 = r12.IsEnabledMessageCompanion
            if (r2 == 0) goto L76
        L70:
            java.lang.Object r1 = r2.invoke(r1)
            kotlin.Unit r1 = (kotlin.Unit) r1
        L76:
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r12.ColorUtils
            if (r1 == 0) goto L7d
            r1.invoke()
        L7d:
            r12.dismiss()
            int r12 = br.com.xp.signature.modal.presentation.SignatureView.WakelockPlusApiCompanion
            int r12 = r12 + 75
            int r1 = r12 % 128
            br.com.xp.signature.modal.presentation.SignatureView.ToggleMessage = r1
            int r12 = r12 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.signature.modal.presentation.SignatureView.IsEnabledMessageCompanion(br.com.xp.signature.modal.presentation.SignatureView):void");
    }

    private static final void IsEnabledMessage(SignatureView signatureView) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 111;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(signatureView, "");
        ForgotSignatureActivity.Companion companion = ForgotSignatureActivity.INSTANCE;
        Context contextRequireContext = signatureView.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        signatureView.startActivity(ForgotSignatureActivity.Companion.IsEnabledMessageCompanion(contextRequireContext));
        int i4 = WakelockPlusApiCompanion + 37;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 76 / 0;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        TextView textView = ((ElectronicSignatureBottomSheetBinding) ColorUtils(-1388620826, BinarySearchSeeker.ColorUtils(), new Object[]{this}, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), 1388620828)).ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(textView, "");
        InitialValueObservable<CharSequence> initialValueObservableIsEnabledMessageCompanion = RxTextView.IsEnabledMessageCompanion(textView);
        final Function1 function1 = new Function1() { // from class: br.com.xp.signature.modal.presentation.SignatureView$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 109;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$_mCPKNO0h2mMwnl3AaZVxsoNWUc = SignatureView.$r8$lambda$_mCPKNO0h2mMwnl3AaZVxsoNWUc(this.ColorUtilsCompanion, (CharSequence) obj);
                int i5 = IsEnabledMessageCompanion + 57;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unit$r8$lambda$_mCPKNO0h2mMwnl3AaZVxsoNWUc;
            }
        };
        initialValueObservableIsEnabledMessageCompanion.map(new Function() { // from class: br.com.xp.signature.modal.presentation.SignatureView$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 69;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    SignatureView.$r8$lambda$TGqTYxBHPwx1LhmHYgbRbrbHA5c(function1, obj);
                    throw null;
                }
                Unit unit$r8$lambda$TGqTYxBHPwx1LhmHYgbRbrbHA5c = SignatureView.$r8$lambda$TGqTYxBHPwx1LhmHYgbRbrbHA5c(function1, obj);
                int i4 = FlutterError + 73;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return unit$r8$lambda$TGqTYxBHPwx1LhmHYgbRbrbHA5c;
            }
        }).subscribe();
        ((ElectronicSignatureBottomSheetBinding) ColorUtils(-1388620826, BinarySearchSeeker.ColorUtils(), new Object[]{this}, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), 1388620828)).FlutterError.setListener(this);
        ((ElectronicSignatureBottomSheetBinding) ColorUtils(-1388620826, BinarySearchSeeker.ColorUtils(), new Object[]{this}, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), 1388620828)).IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.signature.modal.presentation.SignatureView$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 97;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                SignatureView.$r8$lambda$MlkHw1IqDWCvHCPxkkXvPfjfwkY(this.ColorUtilsCompanion, view);
                if (i4 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        ((ElectronicSignatureBottomSheetBinding) ColorUtils(-1388620826, BinarySearchSeeker.ColorUtils(), new Object[]{this}, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), 1388620828)).IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.signature.modal.presentation.SignatureView$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 93;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                SignatureView.$r8$lambda$o2KgKlURqCuwbD3luGEZ9CvTBm0(this.IsEnabledMessageCompanion, view);
                int i5 = IsEnabledMessage + 117;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        SignatureAnalytics analytics = getAnalytics();
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "");
        analytics.ColorUtilsCompanion((AppCompatActivity) activity, this.FlutterError);
        getPresenter().attachView();
        int i2 = WakelockPlusApiCompanion + 57;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 33 / 0;
        }
    }

    @Override // br.com.xp.signature.modal.domain.SignatureContract.IView
    public final void IsEnabledMessageCompanion(List<Key> p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 105;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            ((ElectronicSignatureBottomSheetBinding) ColorUtils(-1388620826, BinarySearchSeeker.ColorUtils(), new Object[]{this}, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), 1388620828)).FlutterError.setKeyList(p0);
            ((ElectronicSignatureBottomSheetBinding) ColorUtils(-1388620826, BinarySearchSeeker.ColorUtils(), new Object[]{this}, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), 1388620828)).FlutterError.setStatusAndNotify(0);
            return;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        ((ElectronicSignatureBottomSheetBinding) ColorUtils(-1388620826, BinarySearchSeeker.ColorUtils(), new Object[]{this}, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), 1388620828)).FlutterError.setKeyList(p0);
        ((ElectronicSignatureBottomSheetBinding) ColorUtils(-1388620826, BinarySearchSeeker.ColorUtils(), new Object[]{this}, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), 1388620828)).FlutterError.setStatusAndNotify(1);
    }

    @Override // br.com.xp.signature.modal.domain.SignatureContract.IView
    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 47;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ((ElectronicSignatureBottomSheetBinding) ColorUtils(-1388620826, BinarySearchSeeker.ColorUtils(), new Object[]{this}, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), 1388620828)).FlutterError.setStatusAndNotify(3);
        int i4 = WakelockPlusApiCompanion + 59;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.signature.modal.domain.SignatureContract.IView
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 93;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ((ElectronicSignatureBottomSheetBinding) ColorUtils(-1388620826, BinarySearchSeeker.ColorUtils(), new Object[]{this}, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), 1388620828)).FlutterError.setStatusAndNotify(0);
        int i4 = WakelockPlusApiCompanion + 7;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xp.signature.modal.domain.SignatureContract.IView
    public final void FlutterError() {
        String string;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 121;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Context context = getContext();
        if (context != null && (string = context.getString(R.string.IsEnabledMessageCompanion)) != null) {
            Toast.makeText(getContext(), string, 1).show();
        }
        Function0<Unit> function0 = this.ColorUtilsCompanion;
        if (function0 != null) {
            int i4 = ToggleMessage + 121;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                function0.invoke();
            } else {
                function0.invoke();
                throw null;
            }
        }
        dismiss();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032 A[PHI: r1
      0x0032: PHI (r1v6 java.lang.String) = (r1v5 java.lang.String), (r1v8 java.lang.String) binds: [B:10:0x0030, B:7:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // br.com.xp.signature.modal.domain.SignatureContract.IView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtilsCompanion() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.signature.modal.presentation.SignatureView.ToggleMessage
            int r1 = r1 + 75
            int r2 = r1 % 128
            br.com.xp.signature.modal.presentation.SignatureView.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            android.content.Context r1 = r4.getContext()
            if (r1 == 0) goto L49
            int r2 = br.com.xp.signature.modal.presentation.SignatureView.ToggleMessage
            int r2 = r2 + 109
            int r3 = r2 % 128
            br.com.xp.signature.modal.presentation.SignatureView.WakelockPlusApiCompanion = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L2a
            int r2 = br.com.xp.signature.R.string.FlutterError
            java.lang.String r1 = r1.getString(r2)
            r2 = 29
            int r2 = r2 / 0
            if (r1 == 0) goto L49
            goto L32
        L2a:
            int r2 = br.com.xp.signature.R.string.FlutterError
            java.lang.String r1 = r1.getString(r2)
            if (r1 == 0) goto L49
        L32:
            int r2 = br.com.xp.signature.modal.presentation.SignatureView.WakelockPlusApiCompanion
            int r2 = r2 + 113
            int r3 = r2 % 128
            br.com.xp.signature.modal.presentation.SignatureView.ToggleMessage = r3
            int r2 = r2 % r0
            android.content.Context r0 = r4.getContext()
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r2 = 1
            android.widget.Toast r0 = android.widget.Toast.makeText(r0, r1, r2)
            r0.show()
        L49:
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r4.ColorUtilsCompanion
            if (r0 == 0) goto L50
            r0.invoke()
        L50:
            r4.dismiss()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.signature.modal.presentation.SignatureView.ColorUtilsCompanion():void");
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SignatureView signatureView = (SignatureView) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 81;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        ((ElectronicSignatureBottomSheetBinding) ColorUtils(-1388620826, BinarySearchSeeker.ColorUtils(), new Object[]{signatureView}, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), 1388620828)).ColorUtilsCompanion.setText(str);
        int i4 = ToggleMessage + 89;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 39 / 0;
        }
        return null;
    }

    @Override // br.com.xp.components.keyboard.view.KeyboardListener
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 1;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        getPresenter().attachView();
        int i4 = ToggleMessage + 35;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        SignatureView signatureView = (SignatureView) objArr[0];
        FragmentManager fragmentManager = (FragmentManager) objArr[1];
        String str = (String) objArr[2];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 109;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fragmentManager, "");
        if (str != null) {
            int i4 = WakelockPlusApiCompanion + 93;
            ToggleMessage = i4 % 128;
            if (i4 % 2 == 0) {
                signatureView.FlutterError = str;
                throw null;
            }
            signatureView.FlutterError = str;
        }
        super.show(fragmentManager, "SignatureView");
        return null;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 19;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Function0<Unit> function0 = this.ColorUtilsCompanion;
        if (function0 != null) {
            function0.invoke();
        }
        super.onCancel(p0);
        int i3 = ToggleMessage + 45;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 87 / 0;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        SignatureView signatureView = (SignatureView) objArr[0];
        DialogInterface dialogInterface = (DialogInterface) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 73;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(dialogInterface, "");
            Function0<Unit> function0 = signatureView.IsEnabledMessage;
            throw null;
        }
        Intrinsics.checkNotNullParameter(dialogInterface, "");
        Function0<Unit> function02 = signatureView.IsEnabledMessage;
        if (function02 != null) {
            int i3 = ToggleMessage + 37;
            WakelockPlusApiCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                function02.invoke();
                int i4 = 93 / 0;
            } else {
                function02.invoke();
            }
        }
        super.onDismiss(dialogInterface);
        return null;
    }

    public final SignatureView IsEnabledMessageCompanion(Function1<? super List<Key>, Unit> p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 17;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion = p0;
        if (i3 != 0) {
            int i4 = 92 / 0;
        }
        int i5 = WakelockPlusApiCompanion + 105;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return this;
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void show(FragmentManager p0, String p1) {
        ColorUtils(-1489304702, BinarySearchSeeker.ColorUtils(), new Object[]{this, p0, p1}, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), 1489304702);
    }

    public final void setPresenter(SignaturePresenter signaturePresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 117;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(signaturePresenter, "");
        this.presenter = signaturePresenter;
        int i4 = ToggleMessage + 11;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 67 / 0;
        }
    }

    @Override // br.com.xp.components.keyboard.view.KeyboardListener
    public final void FlutterError(String p0) {
        ColorUtils(-155171109, BinarySearchSeeker.ColorUtils(), new Object[]{this, p0}, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), 155171110);
    }

    public final void setAnalytics(SignatureAnalytics signatureAnalytics) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 65;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Intrinsics.checkNotNullParameter(signatureAnalytics, "");
        this.analytics = signatureAnalytics;
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanion + 21;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface p0) {
        ColorUtils(-1869383985, BinarySearchSeeker.ColorUtils(), new Object[]{this, p0}, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), 1869383988);
    }

    private static /* synthetic */ void FlutterError(SignatureView signatureView, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 85;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(signatureView);
            Callback.onClick_exit();
            int i4 = ToggleMessage + 53;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ColorUtils(SignatureView signatureView, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 111;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessageCompanion(signatureView);
            Callback.onClick_exit();
            int i4 = WakelockPlusApiCompanion + 65;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private final ElectronicSignatureBottomSheetBinding ToggleMessage() {
        return (ElectronicSignatureBottomSheetBinding) ColorUtils(-1388620826, BinarySearchSeeker.ColorUtils(), new Object[]{this}, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), 1388620828);
    }

    static {
        int i = WakelockPlusApi + 23;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void $r8$lambda$o2KgKlURqCuwbD3luGEZ9CvTBm0(SignatureView signatureView, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 5;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(signatureView, view);
        int i4 = ToggleMessage + 103;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit $r8$lambda$_mCPKNO0h2mMwnl3AaZVxsoNWUc(SignatureView signatureView, CharSequence charSequence) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 57;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(signatureView, charSequence);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(signatureView, charSequence);
        int i3 = ToggleMessage + 99;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 99 / 0;
        }
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit $r8$lambda$TGqTYxBHPwx1LhmHYgbRbrbHA5c(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 11;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        int i4 = ToggleMessage + 49;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ void $r8$lambda$MlkHw1IqDWCvHCPxkkXvPfjfwkY(SignatureView signatureView, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 125;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(signatureView, view);
        int i4 = WakelockPlusApiCompanion + 89;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }
}
