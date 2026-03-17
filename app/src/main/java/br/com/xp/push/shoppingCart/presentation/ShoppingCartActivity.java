package br.com.xp.push.shoppingCart.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import br.com.xp.base.BaseMvvmActivityDeprecated;
import br.com.xp.components.XPProgressDialog;
import br.com.xp.components.XPSnackBar;
import br.com.xp.components.keyboard.model.Key;
import br.com.xp.push.R;
import br.com.xp.push.databinding.ActivityShoppingCartBinding;
import br.com.xp.push.shoppingCart.presentation.ShoppingCartViewModelState;
import br.com.xp.push.shoppingCart.presentation.fragment.html.presentation.PushHtmlFragment;
import br.com.xp.push.shoppingCart.presentation.fragment.order.presentation.PushOrderFragment;
import br.com.xp.push.shoppingCart.presentation.fragment.pdf.presentation.PushPdfFragment;
import br.com.xp.push.shoppingCart.presentation.fragment.sign.presentation.PushSignFragment;
import br.com.xp.push.summary.domain.model.PendingItem;
import br.com.xp.shared.extensions.FragmentManagerExtensionsKt;
import br.com.xp.shared.extensions.TransitionAnimation;
import br.com.xp.shared.viewmodel.SafeObserver;
import br.com.xp.signature.modal.presentation.SignatureView;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.R;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.pdfviewer.data.PdfViewerRepositoryImpl;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.android.material.snackbar.Snackbar;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.io.encoding.Base64;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsService;
import o.WakelockPlusApiCodec;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u001f\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0016\u001a\u00020\u00158CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\"\u0010\u001a\u001a\u00020\u00198\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0016\u0010\u000e\u001a\u00020 8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u000f\u0010!"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartActivity;", "Lbr/com/xp/base/BaseMvvmActivityDeprecated;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "ColorUtilsCompanion", "IsEnabledMessage", "Landroidx/fragment/app/Fragment;", "", "p1", "FlutterError", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;)V", "Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartViewModel;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "()Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartViewModel;", "Lbr/com/xp/signature/modal/presentation/SignatureView;", "signatureView", "Lbr/com/xp/signature/modal/presentation/SignatureView;", "getSignatureView", "()Lbr/com/xp/signature/modal/presentation/SignatureView;", "setSignatureView", "(Lbr/com/xp/signature/modal/presentation/SignatureView;)V", "Lbr/com/xp/push/databinding/ActivityShoppingCartBinding;", "Lbr/com/xp/push/databinding/ActivityShoppingCartBinding;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ShoppingCartActivity extends BaseMvvmActivityDeprecated {
    private static int ColorUtils;
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError;
    private static int Messages_gKt;
    private static byte[] ToggleMessageCompanion;
    private static short[] WakelockPlusApi;
    private static int WakelockPlusApiCodec;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private ActivityShoppingCartBinding ColorUtilsCompanion;
    private final ViewModelDelegate IsEnabledMessageCompanion;

    @Inject
    public SignatureView signatureView;
    private static final byte[] $$c = {122, Base64.padSymbol, 103, 127};
    private static final int $$d = 85;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {71, -7, -53, 78, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 18;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(byte r6, int r7, short r8) {
        /*
            int r7 = r7 * 4
            int r7 = 3 - r7
            byte[] r0 = br.com.xp.push.shoppingCart.presentation.ShoppingCartActivity.$$c
            int r8 = r8 * 4
            int r8 = r8 + 1
            int r6 = r6 + 114
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r7
            r6 = r8
            r4 = r2
            goto L2b
        L15:
            r3 = r2
        L16:
            int r7 = r7 + 1
            byte r4 = (byte) r6
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r8) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L25:
            r4 = r0[r7]
            r5 = r3
            r3 = r7
            r7 = r4
            r4 = r5
        L2b:
            int r7 = -r7
            int r6 = r6 + r7
            r7 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.shoppingCart.presentation.ShoppingCartActivity.$$e(byte, int, short):java.lang.String");
    }

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i6;
        int i8 = (~(i7 | i5)) | (~(i7 | i3)) | (~(i5 | i3));
        int i9 = (~(i6 | i3)) | i5;
        int i10 = (~(i3 | i6 | i5)) | (~(i7 | (~i5) | (~i3)));
        int i11 = i6 + i5 + i2 + (862446602 * i) + (395103901 * i4);
        int i12 = i11 * i11;
        int i13 = (((-1892237052) * i6) - 438566912) + ((-683246085) * i5) + (i8 * 402996989) + ((-805993978) * i9) + (402996989 * i10) + ((-1489240064) * i2) + ((-128450560) * i) + ((-674496512) * i4) + ((-1108934656) * i12);
        int i14 = (i6 * 1384179468) + 550727958 + (i5 * 1384180977) + (i8 * 503) + (i9 * (-1006)) + (i10 * 503) + (i2 * 1384179971) + (i * 1640285726) + (i4 * 120803543) + (i12 * 2025127936);
        return i13 + ((i14 * i14) * (-275709952)) != 1 ? IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r5, int r6, byte r7, java.lang.Object[] r8) {
        /*
            int r6 = r6 * 3
            int r6 = r6 + 4
            int r7 = r7 * 3
            int r7 = 73 - r7
            int r5 = r5 + 10
            byte[] r0 = br.com.xp.push.shoppingCart.presentation.ShoppingCartActivity.$$a
            byte[] r1 = new byte[r5]
            r2 = 0
            if (r0 != 0) goto L14
            r4 = r6
            r3 = r2
            goto L26
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r5) goto L24
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L24:
            r4 = r0[r6]
        L26:
            int r6 = r6 + 1
            int r7 = r7 + r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.shoppingCart.presentation.ShoppingCartActivity.a(int, int, byte, java.lang.Object[]):void");
    }

    public ShoppingCartActivity() {
        final ShoppingCartActivity shoppingCartActivity = this;
        this.IsEnabledMessageCompanion = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(ShoppingCartViewModel.class), shoppingCartActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xp.push.shoppingCart.presentation.ShoppingCartActivity$special$$inlined$appViewModel$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            private DaggerViewModelFactory ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtils + 67;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return shoppingCartActivity.getVmFactory();
                }
                shoppingCartActivity.getVmFactory();
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 53;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryColorUtilsCompanion = ColorUtilsCompanion();
                int i4 = IsEnabledMessageCompanion + 99;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return daggerViewModelFactoryColorUtilsCompanion;
            }
        });
    }

    /* JADX INFO: renamed from: br.com.xp.push.shoppingCart.presentation.ShoppingCartActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartActivity$Companion_;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "p1", "Landroid/content/Intent;", "ColorUtilsCompanion", "(Landroid/content/Context;Lbr/com/xp/push/summary/domain/model/PendingItem;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int FlutterError;

        private Companion() {
        }

        public static Intent ColorUtilsCompanion(Context p0, PendingItem p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intent intentPutExtra = new Intent(p0, (Class<?>) ShoppingCartActivity.class).putExtra("BUNDLE_PARENT_PENDING", p1);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "");
            int i2 = ColorUtils + 97;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return intentPutExtra;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        WakelockPlusApiCodec = 0;
        ColorUtils();
        ColorUtilsCompanion = new KProperty[]{Reflection.property1(new PropertyReference1Impl(ShoppingCartActivity.class, "vm", "getVm()Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartViewModel;", 0))};
        INSTANCE = new Companion(null);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 49;
        WakelockPlusApiCodec = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    private final ShoppingCartViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 77;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ShoppingCartViewModel shoppingCartViewModel = (ShoppingCartViewModel) this.IsEnabledMessageCompanion.FlutterError(this, ColorUtilsCompanion[0]);
        int i4 = WakelockPlusApiCompanion + 65;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return shoppingCartViewModel;
    }

    public final SignatureView getSignatureView() {
        int i = 2 % 2;
        SignatureView signatureView = this.signatureView;
        if (signatureView != null) {
            int i2 = ToggleMessage + 13;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            return signatureView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = ToggleMessage + 57;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @Override // br.com.xp.base.BaseMvvmActivityDeprecated, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        super.onCreate(p0);
        this.ColorUtilsCompanion = (ActivityShoppingCartBinding) DataBindingUtil.setContentView(this, R.layout.FlutterError);
        getLifecycle().addObserver(IsEnabledMessageCompanion());
        ActivityShoppingCartBinding activityShoppingCartBinding = this.ColorUtilsCompanion;
        ActivityShoppingCartBinding activityShoppingCartBinding2 = null;
        if (activityShoppingCartBinding == null) {
            int i2 = WakelockPlusApiCompanion + 119;
            ToggleMessage = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityShoppingCartBinding2.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityShoppingCartBinding = null;
        }
        activityShoppingCartBinding.setLifecycleOwner(this);
        ActivityShoppingCartBinding activityShoppingCartBinding3 = this.ColorUtilsCompanion;
        if (activityShoppingCartBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = WakelockPlusApiCompanion + 7;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
        } else {
            activityShoppingCartBinding2 = activityShoppingCartBinding3;
        }
        activityShoppingCartBinding2.FlutterError(IsEnabledMessageCompanion());
        setSupportActionBar((Toolbar) findViewById(R.id.RemoteActionCompatParcelizer));
        ColorUtilsCompanion();
        int i5 = WakelockPlusApiCompanion + 101;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xp.base.BaseMvvmActivityDeprecated, android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        int i = 2 % 2;
        Callback.onOptionsItemSelected_enter(item);
        try {
            Intrinsics.checkNotNullParameter(item, "");
            if (item.getItemId() == 16908332) {
                int i2 = WakelockPlusApiCompanion + 57;
                ToggleMessage = i2 % 128;
                int i3 = i2 % 2;
                onBackPressed();
                int i4 = ToggleMessage + 33;
                WakelockPlusApiCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
            return true;
        } finally {
            Callback.onOptionsItemSelected_exit();
        }
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        IsEnabledMessageCompanion().Messages_gKt().observe(this, new SafeObserver(new Function1() { // from class: br.com.xp.push.shoppingCart.presentation.ShoppingCartActivity$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit$r8$lambda$5GAKbzvYdBJFFFoj86uWXuRCMnQ;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 5;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    unit$r8$lambda$5GAKbzvYdBJFFFoj86uWXuRCMnQ = ShoppingCartActivity.$r8$lambda$5GAKbzvYdBJFFFoj86uWXuRCMnQ(this.FlutterError, (ShoppingCartViewModelState) obj);
                    int i4 = 75 / 0;
                } else {
                    unit$r8$lambda$5GAKbzvYdBJFFFoj86uWXuRCMnQ = ShoppingCartActivity.$r8$lambda$5GAKbzvYdBJFFFoj86uWXuRCMnQ(this.FlutterError, (ShoppingCartViewModelState) obj);
                }
                int i5 = ColorUtils + 75;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unit$r8$lambda$5GAKbzvYdBJFFFoj86uWXuRCMnQ;
                }
                throw null;
            }
        }));
        int i2 = WakelockPlusApiCompanion + 121;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessage(final ShoppingCartActivity shoppingCartActivity, ShoppingCartViewModelState shoppingCartViewModelState) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(shoppingCartActivity, "");
        if (shoppingCartViewModelState instanceof ShoppingCartViewModelState.GoToPdfFragment) {
            PushPdfFragment.Companion companion = PushPdfFragment.INSTANCE;
            ColorUtils(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(5) + 1692262053, R.dimen.IsEnabledMessage(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), new Object[]{shoppingCartActivity, PushPdfFragment.Companion.IsEnabledMessage(((ShoppingCartViewModelState.GoToPdfFragment) shoppingCartViewModelState).ColorUtils()), "PushPdfFragment"}, 1466993419, -1466993419);
        } else if (shoppingCartViewModelState instanceof ShoppingCartViewModelState.GoToHtmlFragment) {
            PushHtmlFragment.Companion companion2 = PushHtmlFragment.INSTANCE;
            ColorUtils(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(5) + 1692262053, R.dimen.IsEnabledMessage(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), new Object[]{shoppingCartActivity, PushHtmlFragment.Companion.ColorUtils(((ShoppingCartViewModelState.GoToHtmlFragment) shoppingCartViewModelState).FlutterError()), "PushHtmlFragment"}, 1466993419, -1466993419);
        } else if (!(!(shoppingCartViewModelState instanceof ShoppingCartViewModelState.GoToOrderFragmentWithAnOrder))) {
            PushOrderFragment.Companion companion3 = PushOrderFragment.INSTANCE;
            ColorUtils(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(5) + 1692262053, R.dimen.IsEnabledMessage(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), new Object[]{shoppingCartActivity, PushOrderFragment.Companion.ColorUtils(((ShoppingCartViewModelState.GoToOrderFragmentWithAnOrder) shoppingCartViewModelState).FlutterError(), null), "PushOrderFragment"}, 1466993419, -1466993419);
        } else if (shoppingCartViewModelState instanceof ShoppingCartViewModelState.GoToOrderFragmentWithAnRolloutOrder) {
            int i2 = WakelockPlusApiCompanion + 73;
            ToggleMessage = i2 % 128;
            if (i2 % 2 != 0) {
                PushOrderFragment.Companion companion4 = PushOrderFragment.INSTANCE;
                ColorUtils(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(5) + 1692262053, R.dimen.IsEnabledMessage(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), new Object[]{shoppingCartActivity, PushOrderFragment.Companion.ColorUtils(null, ((ShoppingCartViewModelState.GoToOrderFragmentWithAnRolloutOrder) shoppingCartViewModelState).IsEnabledMessageCompanion()), "PushOrderFragment"}, 1466993419, -1466993419);
                throw null;
            }
            PushOrderFragment.Companion companion5 = PushOrderFragment.INSTANCE;
            ColorUtils(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(5) + 1692262053, R.dimen.IsEnabledMessage(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), new Object[]{shoppingCartActivity, PushOrderFragment.Companion.ColorUtils(null, ((ShoppingCartViewModelState.GoToOrderFragmentWithAnRolloutOrder) shoppingCartViewModelState).IsEnabledMessageCompanion()), "PushOrderFragment"}, 1466993419, -1466993419);
        } else if (shoppingCartViewModelState instanceof ShoppingCartViewModelState.GoToSignFragment) {
            int i3 = ToggleMessage + 65;
            WakelockPlusApiCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                PushSignFragment.Companion companion6 = PushSignFragment.INSTANCE;
                ColorUtils(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(5) + 1692262053, R.dimen.IsEnabledMessage(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), new Object[]{shoppingCartActivity, PushSignFragment.Companion.ColorUtilsCompanion(((ShoppingCartViewModelState.GoToSignFragment) shoppingCartViewModelState).ColorUtils()), "PushSignFragment"}, 1466993419, -1466993419);
                throw null;
            }
            PushSignFragment.Companion companion7 = PushSignFragment.INSTANCE;
            ColorUtils(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(5) + 1692262053, R.dimen.IsEnabledMessage(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), new Object[]{shoppingCartActivity, PushSignFragment.Companion.ColorUtilsCompanion(((ShoppingCartViewModelState.GoToSignFragment) shoppingCartViewModelState).ColorUtils()), "PushSignFragment"}, 1466993419, -1466993419);
        } else if (shoppingCartViewModelState instanceof ShoppingCartViewModelState.ShowEletronicSignature) {
            SignatureView signatureViewIsEnabledMessageCompanion = shoppingCartActivity.getSignatureView().IsEnabledMessageCompanion(new Function1() { // from class: br.com.xp.push.shoppingCart.presentation.ShoppingCartActivity$$ExternalSyntheticLambda1
                private static int ColorUtils = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtils + 21;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    ShoppingCartActivity shoppingCartActivity2 = this.ColorUtilsCompanion;
                    List list = (List) obj;
                    if (i6 != 0) {
                        return ShoppingCartActivity.$r8$lambda$PNx6RI4tiuy3K3pkV1CubCkOwkU(shoppingCartActivity2, list);
                    }
                    ShoppingCartActivity.$r8$lambda$PNx6RI4tiuy3K3pkV1CubCkOwkU(shoppingCartActivity2, list);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            });
            FragmentManager supportFragmentManager = shoppingCartActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "");
            signatureViewIsEnabledMessageCompanion.show(supportFragmentManager, "ShoppingCart");
        } else if (!(!(shoppingCartViewModelState instanceof ShoppingCartViewModelState.ShowLoading))) {
            XPProgressDialog xpProgressDialog = shoppingCartActivity.getXpProgressDialog();
            if (xpProgressDialog != null) {
                XPProgressDialog.show$default(xpProgressDialog, shoppingCartActivity.getSupportFragmentManager(), false, 0L, br.com.xp.push.R.color.IsEnabledMessageCompanion, 4, null);
            }
        } else if (shoppingCartViewModelState instanceof ShoppingCartViewModelState.HideLoading) {
            int i4 = WakelockPlusApiCompanion + 53;
            ToggleMessage = i4 % 128;
            if (i4 % 2 != 0) {
                shoppingCartActivity.IsEnabledMessage();
                throw null;
            }
            shoppingCartActivity.IsEnabledMessage();
        } else if (shoppingCartViewModelState instanceof ShoppingCartViewModelState.ShowOrderSuccess) {
            shoppingCartActivity.hideLoadingNow();
            XPSnackBar xPSnackBar = XPSnackBar.INSTANCE;
            View viewFindViewById = shoppingCartActivity.findViewById(br.com.xp.push.R.id.ArtificialStackFrames);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "");
            String string = shoppingCartActivity.getResources().getString(br.com.xp.push.R.string.WakelockPlusApiCompanionExternalSyntheticLambda1);
            Intrinsics.checkNotNullExpressionValue(string, "");
            XPSnackBar.IsEnabledMessage(viewFindViewById, string, 0, 1).addCallback(new Snackbar.Callback() { // from class: br.com.xp.push.shoppingCart.presentation.ShoppingCartActivity$setupObservers$1$2
                private static int ColorUtils = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // com.google.android.material.snackbar.Snackbar.Callback, com.google.android.material.snackbar.BaseTransientBottomBar.BaseCallback
                public final /* bridge */ /* synthetic */ void onDismissed(Snackbar snackbar, int i5) {
                    int i6 = 2 % 2;
                    int i7 = ColorUtils + 45;
                    IsEnabledMessageCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    onDismissed(snackbar, i5);
                    int i9 = ColorUtils + 67;
                    IsEnabledMessageCompanion = i9 % 128;
                    int i10 = i9 % 2;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.google.android.material.snackbar.Snackbar.Callback
                public final void onDismissed(Snackbar p0, int p1) {
                    int i5 = 2 % 2;
                    int i6 = ColorUtils + 69;
                    IsEnabledMessageCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    super.onDismissed(p0, p1);
                    this.FlutterError.finish();
                    int i8 = ColorUtils + 7;
                    IsEnabledMessageCompanion = i8 % 128;
                    int i9 = i8 % 2;
                }
            }).show();
        } else {
            if (!(shoppingCartViewModelState instanceof ShoppingCartViewModelState.ShowOrderFailure)) {
                throw new NoWhenBranchMatchedException();
            }
            shoppingCartActivity.hideLoading();
            XPSnackBar xPSnackBar2 = XPSnackBar.INSTANCE;
            View viewFindViewById2 = shoppingCartActivity.findViewById(br.com.xp.push.R.id.ArtificialStackFrames);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "");
            String string2 = shoppingCartActivity.getResources().getString(br.com.xp.push.R.string.WakelockPlusApi);
            Intrinsics.checkNotNullExpressionValue(string2, "");
            XPSnackBar.IsEnabledMessage(viewFindViewById2, string2, 0, 0).show();
        }
        return Unit.INSTANCE;
    }

    private static final Unit ColorUtils(ShoppingCartActivity shoppingCartActivity, List list) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 103;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(shoppingCartActivity, "");
            Intrinsics.checkNotNullParameter(list, "");
            shoppingCartActivity.IsEnabledMessageCompanion().ColorUtilsCompanion((List<Key>) list);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(shoppingCartActivity, "");
        Intrinsics.checkNotNullParameter(list, "");
        shoppingCartActivity.IsEnabledMessageCompanion().ColorUtilsCompanion((List<Key>) list);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 67;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            getXpProgressDialog();
            throw null;
        }
        XPProgressDialog xpProgressDialog = getXpProgressDialog();
        if (xpProgressDialog != null) {
            xpProgressDialog.dismiss();
        }
        int i3 = ToggleMessage + 31;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 44 / 0;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        ShoppingCartActivity shoppingCartActivity = (ShoppingCartActivity) objArr[0];
        Fragment fragment = (Fragment) objArr[1];
        String str = (String) objArr[2];
        int i = 2 % 2;
        TransitionAnimation.RightEnterLeftOutAnim rightEnterLeftOutAnim = TransitionAnimation.NoAnim.INSTANCE;
        List<Fragment> listColorUtilsCompanion = shoppingCartActivity.getSupportFragmentManager().ToggleMessage.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(listColorUtilsCompanion, "");
        Object obj = null;
        if (!listColorUtilsCompanion.isEmpty()) {
            int i2 = WakelockPlusApiCompanion + 55;
            ToggleMessage = i2 % 128;
            if (i2 % 2 != 0) {
                TransitionAnimation.RightEnterLeftOutAnim rightEnterLeftOutAnim2 = TransitionAnimation.RightEnterLeftOutAnim.INSTANCE;
                obj.hashCode();
                throw null;
            }
            rightEnterLeftOutAnim = TransitionAnimation.RightEnterLeftOutAnim.INSTANCE;
        }
        TransitionAnimation transitionAnimation = rightEnterLeftOutAnim;
        FragmentManager supportFragmentManager = shoppingCartActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "");
        FragmentManagerExtensionsKt.ColorUtilsCompanion$default(supportFragmentManager, br.com.xp.push.R.id._CREATION, fragment, str, false, transitionAnimation, false, 32, null);
        int i3 = WakelockPlusApiCompanion + 95;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private static void b(short s, int i, byte b, int i2, int i3, Object[] objArr) throws Throwable {
        boolean z;
        int i4 = 2 % 2;
        WakelockPlusApiCodec wakelockPlusApiCodec = new WakelockPlusApiCodec();
        StringBuilder sb = new StringBuilder();
        try {
            Object[] objArr2 = {Integer.valueOf(i2), Integer.valueOf(ColorUtils)};
            Object objColorUtils = ICustomTabsService.ColorUtils(-61397787);
            char c = '0';
            if (objColorUtils == null) {
                byte b2 = (byte) 2;
                byte b3 = (byte) (b2 - 2);
                objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (35024 - View.getDefaultSize(0, 0)), (ViewConfiguration.getWindowTouchSlop() >> 8) + 944, TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 38, 132430113, false, $$e(b2, b3, b3), new Class[]{Integer.TYPE, Integer.TYPE});
            }
            int iIntValue = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
            int i5 = (iIntValue == -1 ? 0 : 1) ^ 1;
            long j = 0;
            if (i5 != 0) {
                byte[] bArr = ToggleMessageCompanion;
                if (bArr != null) {
                    int length = bArr.length;
                    byte[] bArr2 = new byte[length];
                    int i6 = 0;
                    while (i6 < length) {
                        try {
                            Object[] objArr3 = {Integer.valueOf(bArr[i6])};
                            Object objColorUtils2 = ICustomTabsService.ColorUtils(1960703134);
                            if (objColorUtils2 == null) {
                                int iIndexOf = TextUtils.indexOf("", c) + 3297;
                                int i7 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 34;
                                byte b4 = (byte) ($$d & 3);
                                byte b5 = (byte) (b4 - 1);
                                objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.uptimeMillis() > j ? 1 : (SystemClock.uptimeMillis() == j ? 0 : -1)) - 1), iIndexOf, i7, -1888589478, false, $$e(b4, b5, b5), new Class[]{Integer.TYPE});
                            }
                            bArr2[i6] = ((Byte) ((Method) objColorUtils2).invoke(null, objArr3)).byteValue();
                            i6++;
                            c = '0';
                            j = 0;
                        } catch (Throwable th) {
                            Throwable cause = th.getCause();
                            if (cause == null) {
                                throw th;
                            }
                            throw cause;
                        }
                    }
                    bArr = bArr2;
                }
                if (bArr != null) {
                    int i8 = $10 + 85;
                    $11 = i8 % 128;
                    int i9 = i8 % 2;
                    byte[] bArr3 = ToggleMessageCompanion;
                    Object[] objArr4 = {Integer.valueOf(i3), Integer.valueOf(FlutterError)};
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(-61397787);
                    if (objColorUtils3 == null) {
                        byte b6 = (byte) 2;
                        byte b7 = (byte) (b6 - 2);
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (Drawable.resolveOpacity(0, 0) + 35024), (ViewConfiguration.getScrollBarSize() >> 8) + 944, TextUtils.indexOf("", "", 0, 0) + 37, 132430113, false, $$e(b6, b7, b7), new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue()]) ^ (-5252869659652478536L))) + ((int) (((long) ColorUtils) ^ (-5252869659652478536L))));
                    int i10 = $11 + 115;
                    $10 = i10 % 128;
                    int i11 = i10 % 2;
                } else {
                    iIntValue = (short) (((short) (((long) WakelockPlusApi[i3 + ((int) (((long) FlutterError) ^ (-5252869659652478536L)))]) ^ (-5252869659652478536L))) + ((int) (((long) ColorUtils) ^ (-5252869659652478536L))));
                }
            }
            if (iIntValue > 0) {
                int i12 = $11 + 29;
                $10 = i12 % 128;
                int i13 = i12 % 2;
                wakelockPlusApiCodec.IsEnabledMessage = ((i3 + iIntValue) - 2) + ((int) (((long) FlutterError) ^ (-5252869659652478536L))) + i5;
                Object[] objArr5 = {wakelockPlusApiCodec, Integer.valueOf(i), Integer.valueOf(Messages_gKt), sb};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(232379972);
                if (objColorUtils4 == null) {
                    byte b8 = (byte) 0;
                    byte b9 = b8;
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 906, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 37, -160806016, false, $$e(b8, b9, b9), new Class[]{Object.class, Integer.TYPE, Integer.TYPE, Object.class});
                }
                ((StringBuilder) ((Method) objColorUtils4).invoke(null, objArr5)).append(wakelockPlusApiCodec.FlutterError);
                wakelockPlusApiCodec.ColorUtilsCompanion = wakelockPlusApiCodec.FlutterError;
                byte[] bArr4 = ToggleMessageCompanion;
                if (bArr4 != null) {
                    int i14 = $10 + 121;
                    $11 = i14 % 128;
                    int i15 = i14 % 2;
                    int length2 = bArr4.length;
                    byte[] bArr5 = new byte[length2];
                    int i16 = 0;
                    while (i16 < length2) {
                        int i17 = $11 + 117;
                        $10 = i17 % 128;
                        if (i17 % 2 != 0) {
                            bArr5[i16] = (byte) (((long) bArr4[i16]) ^ (-5252869659652478536L));
                        } else {
                            bArr5[i16] = (byte) (((long) bArr4[i16]) ^ (-5252869659652478536L));
                            i16++;
                        }
                    }
                    bArr4 = bArr5;
                }
                if (bArr4 != null) {
                    int i18 = $10 + 115;
                    $11 = i18 % 128;
                    int i19 = i18 % 2;
                    z = true;
                } else {
                    z = false;
                }
                wakelockPlusApiCodec.ColorUtils = 1;
                int i20 = $11 + 97;
                $10 = i20 % 128;
                int i21 = i20 % 2;
                while (wakelockPlusApiCodec.ColorUtils < iIntValue) {
                    if (z) {
                        byte[] bArr6 = ToggleMessageCompanion;
                        wakelockPlusApiCodec.IsEnabledMessage = wakelockPlusApiCodec.IsEnabledMessage - 1;
                        wakelockPlusApiCodec.FlutterError = (char) (wakelockPlusApiCodec.ColorUtilsCompanion + (((byte) (((byte) (((long) bArr6[r7]) ^ (-5252869659652478536L))) + s)) ^ b));
                    } else {
                        short[] sArr = WakelockPlusApi;
                        wakelockPlusApiCodec.IsEnabledMessage = wakelockPlusApiCodec.IsEnabledMessage - 1;
                        wakelockPlusApiCodec.FlutterError = (char) (wakelockPlusApiCodec.ColorUtilsCompanion + (((short) (((short) (((long) sArr[r7]) ^ (-5252869659652478536L))) + s)) ^ b));
                    }
                    sb.append(wakelockPlusApiCodec.FlutterError);
                    wakelockPlusApiCodec.ColorUtilsCompanion = wakelockPlusApiCodec.FlutterError;
                    wakelockPlusApiCodec.ColorUtils++;
                }
            }
            objArr[0] = sb.toString();
        } catch (Throwable th2) {
            Throwable cause2 = th2.getCause();
            if (cause2 == null) {
                throw th2;
            }
            throw cause2;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) throws Throwable {
        int i;
        Object[] objArr2;
        ShoppingCartActivity shoppingCartActivity = (ShoppingCartActivity) objArr[0];
        int i2 = 2 % 2;
        super.attachBaseContext((Context) objArr[1]);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char c = (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
            int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 872;
            int iCombineMeasuredStates = View.combineMeasuredStates(0, 0) + 35;
            byte[] bArr = $$a;
            byte b = (byte) (-bArr[23]);
            byte b2 = bArr[15];
            Object[] objArr3 = new Object[1];
            a(b, b2, b2, objArr3);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c, scrollBarSize, iCombineMeasuredStates, 573025130, false, (String) objArr3[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr4 = new Object[1];
        b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 38), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 948595563, (byte) Color.alpha(0), (-22) - ExpandableListView.getPackedPositionChild(0L), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_range_picker_title).substring(0, 5).codePointAt(2) + 9908184, objArr4);
        Class<?> cls = Class.forName((String) objArr4[0]);
        Object[] objArr5 = new Object[1];
        b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 35), 948595601 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.fingerprint_error_no_fingerprints).substring(0, 1).length(), (byte) (TextUtils.indexOf((CharSequence) "", '0', 0) + 1), (-28) - Color.argb(0, 0, 0, 0), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.exo_download_paused).substring(0, 14).codePointAt(8) + 9908198, objArr5);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr5[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            int maximumFlingVelocity = 872 - (ViewConfiguration.getMaximumFlingVelocity() >> 16);
            int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 35;
            byte[] bArr2 = $$a;
            byte b3 = bArr2[15];
            Object[] objArr6 = new Object[1];
            a(b3, (byte) (b3 | 8), (byte) (-bArr2[18]), objArr6);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (AndroidCharacter.getMirror('0') - '0'), maximumFlingVelocity, minimumFlingVelocity, -1719256914, false, (String) objArr6[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i3 = ToggleMessage + 45;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cNormalizeMetaState = (char) KeyEvent.normalizeMetaState(0);
                int iAlpha = Color.alpha(0) + 872;
                int size = View.MeasureSpec.getSize(0) + 35;
                byte[] bArr3 = $$a;
                Object[] objArr7 = new Object[1];
                a((byte) (-bArr3[18]), (byte) (-bArr3[34]), bArr3[8], objArr7);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cNormalizeMetaState, iAlpha, size, 1224434860, false, (String) objArr7[0], null);
            }
            Object[] objArr8 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i5 = ((int[]) objArr8[2])[0];
            int i6 = ((int[]) objArr8[3])[0];
            String[] strArr = (String[]) objArr8[1];
            int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
            int i7 = ~((-242362862) | iFreeMemory);
            int i8 = ~iFreeMemory;
            int i9 = (((284191028 + ((i7 | (~(913227671 | i8))) * (-1808))) + (((~((-107096454) | iFreeMemory)) | (~(i8 | 1048494079))) * 904)) + ((((~(iFreeMemory | (-913227672))) | 135266408) | (~(242362861 | i8))) * 904)) - 2127482361;
            int i10 = (i9 << 13) ^ i9;
            int i11 = i10 ^ (i10 >>> 17);
            ((int[]) objArr2[0])[0] = i11 ^ (i11 << 5);
            i = 2;
        } else {
            Object[] objArr9 = new Object[1];
            b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 25), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 948595572, (byte) (TextUtils.lastIndexOf("", '0', 0, 0) + 1), View.resolveSizeAndState(0, 0, 0) - 27, (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 9908326, objArr9);
            Class<?> cls2 = Class.forName((String) objArr9[0]);
            Object[] objArr10 = new Object[1];
            b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_picker_headline).substring(6, 7).length() - 93), 948595606 - Color.red(0), (byte) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 62, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_input_title).substring(0, 5).codePointAt(0) + 9908259, objArr10);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr10[0], Object.class).invoke(null, shoppingCartActivity)).intValue();
            try {
                Object[] objArr11 = {525101932};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getScrollBarSize() >> 8), 1188 - (Process.myTid() >> 22), 33 - ExpandableListView.getPackedPositionGroup(0L), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr12 = {Integer.valueOf(iIntValue), 0, -2127482361, ((Constructor) objColorUtils4).newInstance(objArr11), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char packedPositionChild = (char) (ExpandableListView.getPackedPositionChild(0L) + 1);
                    int i12 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 872;
                    int i13 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 36;
                    byte[] bArr4 = $$a;
                    Object[] objArr13 = new Object[1];
                    a((byte) (-bArr4[18]), (byte) (-bArr4[34]), bArr4[8], objArr13);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionChild, i12, i13, -905420359, false, (String) objArr13[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) TextUtils.indexOf("", "", 0), 1090 - Color.argb(0, 0, 0, 0), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 52), Boolean.TYPE});
                }
                Object[] objArr14 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr12);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char size2 = (char) View.MeasureSpec.getSize(0);
                    int modifierMetaStateMask = 871 - ((byte) KeyEvent.getModifierMetaStateMask());
                    int mode = View.MeasureSpec.getMode(0) + 35;
                    byte[] bArr5 = $$a;
                    Object[] objArr15 = new Object[1];
                    a((byte) (-bArr5[18]), (byte) (-bArr5[34]), bArr5[8], objArr15);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(size2, modifierMetaStateMask, mode, 1224434860, false, (String) objArr15[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr14);
                try {
                    Object[] objArr16 = new Object[1];
                    b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 38), View.MeasureSpec.getSize(0) + 948595598, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(15) + SpaySdk.ERROR_DUPLICATED_SDK_API_CALLED), (ViewConfiguration.getMinimumFlingVelocity() >> 16) - 21, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_menu_ctrl_shortcut_label).substring(0, 5).length() + 9908287, objArr16);
                    Class<?> cls3 = Class.forName((String) objArr16[0]);
                    Object[] objArr17 = new Object[1];
                    b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.use_face_label).substring(0, 2).length() - 19), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.confirm_device_credential_password).substring(0, 2).codePointAt(0) + 948595517, (byte) Color.red(0), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_input_invalid_year_range).substring(11, 12).length() - 29, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.exo_download_paused_for_wifi).substring(0, 10).codePointAt(8) + 9908198, objArr17);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr17[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        int i14 = 873 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
                        int iKeyCodeFromString = 35 - KeyEvent.keyCodeFromString("");
                        byte[] bArr6 = $$a;
                        byte b4 = bArr6[15];
                        Object[] objArr18 = new Object[1];
                        a(b4, (byte) (b4 | 8), (byte) (-bArr6[18]), objArr18);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), i14, iKeyCodeFromString, -1719256914, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char packedPositionType = (char) ExpandableListView.getPackedPositionType(0L);
                        int i15 = 873 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                        int iRed = Color.red(0) + 35;
                        byte[] bArr7 = $$a;
                        byte b5 = (byte) (-bArr7[23]);
                        byte b6 = bArr7[15];
                        Object[] objArr19 = new Object[1];
                        a(b5, b6, b6, objArr19);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionType, i15, iRed, 573025130, false, (String) objArr19[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    int i16 = ToggleMessage + 19;
                    WakelockPlusApiCompanion = i16 % 128;
                    i = 2;
                    int i17 = i16 % 2;
                    objArr2 = objArr14;
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        int i18 = ((int[]) objArr2[3])[0];
        int i19 = ((int[]) objArr2[i])[0];
        if (i19 == i18) {
            int i20 = ToggleMessage + 117;
            WakelockPlusApiCompanion = i20 % 128;
            int i21 = i20 % i;
            Object[] objArr20 = new Object[4];
            objArr20[0] = new int[1];
            objArr20[i] = new int[]{i};
            objArr20[3] = new int[]{i};
            int i22 = ((int[]) objArr2[0])[0];
            int i23 = ((int[]) objArr2[i])[0];
            int i24 = ((int[]) objArr2[3])[0];
            objArr20[1] = (String[]) objArr2[1];
            int i25 = (int) Runtime.getRuntime().totalMemory();
            int i26 = ~i25;
            int i27 = (~((-177307276) | i26)) | 167864969;
            int i28 = ~(i25 | 987725563);
            int i29 = i22 + (-475540950) + ((i27 | i28) * AppToAppConstants.ERROR_INVALID_CARD) + ((i28 | (~(i26 | (-9442307)))) * 502);
            int i30 = (i29 << 13) ^ i29;
            int i31 = i30 ^ (i30 >>> 17);
            ((int[]) objArr20[0])[0] = i31 ^ (i31 << 5);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr2 = (String[]) objArr2[1];
        if (strArr2 != null) {
            int i32 = 0;
            while (i32 < strArr2.length) {
                arrayList.add(strArr2[i32]);
                i32++;
                int i33 = WakelockPlusApiCompanion + 119;
                ToggleMessage = i33 % 128;
                int i34 = i33 % 2;
            }
        }
        int[] iArr = new int[i19];
        int i35 = i19 - 1;
        iArr[i35] = 1;
        Toast.makeText((Context) null, iArr[((i19 * i35) % 2) - 1], 1).show();
        Object[] objArr21 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i36 = ((int[]) objArr2[0])[0];
        int i37 = ((int[]) objArr2[2])[0];
        int i38 = ((int[]) objArr2[3])[0];
        String[] strArr3 = (String[]) objArr2[1];
        int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
        int i39 = ~iElapsedRealtime;
        int i40 = i36 + 1498844068 + ((~((-305619987) | i39)) * 979) + ((iElapsedRealtime | 849970546) * (-979)) + (((~(iElapsedRealtime | (-305619987))) | (~(i39 | 849970546))) * 979);
        int i41 = (i40 << 13) ^ i40;
        int i42 = i41 ^ (i41 >>> 17);
        ((int[]) objArr21[0])[0] = i42 ^ (i42 << 5);
        return null;
    }

    static void ColorUtils() {
        FlutterError = -476813820;
        ColorUtils = 486320531;
        Messages_gKt = -611762837;
        ToggleMessageCompanion = new byte[]{-92, -80, -81, -123, 82, -92, -67, -83, -74, -126, -127, 119, -96, -19, 102, -73, -74, -87, -102, -78, -103, -79, -83, -66, -95, -92, -75, -100, 71, -88, ByteSourceJsonBootstrapper.UTF8_BOM_2, -84, -104, -66, -96, -73, SignedBytes.MAX_POWER_OF_TWO, -80, -71, -107, -108, 118, -72, -84, 68, -3, 108, 74, -92, 70, -27, -23, 48, -113, -23, -42, -51, -109, -39, -33, -23, -38, -35, -27, ByteSourceJsonBootstrapper.UTF8_BOM_1, -72, -72, -72, -72};
    }

    @Override // br.com.xp.base.BaseMvvmActivityDeprecated, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        int iFlutterError = PdfViewerRepositoryImpl.FlutterError();
        ColorUtils(R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage(), iFlutterError, R.dimen.IsEnabledMessage(), new Object[]{this, context}, -1884695055, 1884695056);
    }

    @Override // br.com.xp.base.BaseMvvmActivityDeprecated, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 77;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = ToggleMessage + 121;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.base.BaseMvvmActivityDeprecated, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 11;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = WakelockPlusApiCompanion + 61;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 21 / 0;
        }
    }

    @Override // br.com.xp.base.BaseMvvmActivityDeprecated, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 63;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = ToggleMessage + 27;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 48 / 0;
        }
    }

    public final void setSignatureView(SignatureView signatureView) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 65;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(signatureView, "");
        this.signatureView = signatureView;
        int i4 = WakelockPlusApiCompanion + 57;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private final void FlutterError(Fragment p0, String p1) {
        int iFlutterError = PdfViewerRepositoryImpl.FlutterError();
        ColorUtils(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(5) + 1692262053, R.dimen.IsEnabledMessage(), iFlutterError, PdfViewerRepositoryImpl.FlutterError(), new Object[]{this, p0, p1}, 1466993419, -1466993419);
    }

    public static /* synthetic */ Unit $r8$lambda$PNx6RI4tiuy3K3pkV1CubCkOwkU(ShoppingCartActivity shoppingCartActivity, List list) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 51;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(shoppingCartActivity, list);
        }
        ColorUtils(shoppingCartActivity, list);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$5GAKbzvYdBJFFFoj86uWXuRCMnQ(ShoppingCartActivity shoppingCartActivity, ShoppingCartViewModelState shoppingCartViewModelState) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 67;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            IsEnabledMessage(shoppingCartActivity, shoppingCartViewModelState);
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(shoppingCartActivity, shoppingCartViewModelState);
        int i3 = WakelockPlusApiCompanion + 81;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return unitIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }
}
