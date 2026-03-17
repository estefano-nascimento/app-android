package br.com.xpinc.preferencecenter.categories.presentation;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.CompoundButton;
import android.widget.ExpandableListView;
import androidx.appcompat.app.ActionBar;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.MutableLiveData;
import br.com.rico.mobile.R;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.commons.livedata.SafeObserver;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import br.com.xpinc.preferencecenter.categories.domain.model.CheckBoxDataVO;
import br.com.xpinc.preferencecenter.categories.domain.model.PreferenceCenterCategoriesVO;
import br.com.xpinc.preferencecenter.categories.domain.model.PreferenceCenterCategory;
import br.com.xpinc.preferencecenter.core.domain.model.PreferenceCenterModal;
import br.com.xpinc.preferencecenter.core.domain.model.PreferenceCenterSelectAll;
import br.com.xpinc.preferencecenter.databinding.PreferenceCenterCategoriesActivityBinding;
import br.com.xpinc.preferencecenter.information.presentation.decoration.ItemDecorationDivider;
import br.com.xpinc.widgets.shared.extensions.ContextExtensionKt;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import com.google.android.gms.measurement.internal.zzga;
import com.google.common.base.Ascii;
import com.xpinc.soma.alerts.SomaAlert;
import com.xpinc.soma.modals.SomaModalDialog;
import com.xpinc.soma.modals.SomaModalDialog$$ExternalSyntheticLambda0;
import com.xpinc.soma.modals.SomaModalDialog$$ExternalSyntheticLambda13;
import com.xpinc.soma.modals.SomaModalDialog$$ExternalSyntheticLambda23;
import com.xpinc.soma.modals.SomaModalDialog$$ExternalSyntheticLambda27;
import com.xpinc.soma.modals.SomaModalDialog$$ExternalSyntheticLambda29;
import com.xpinc.soma.modals.SomaModalDialog$$ExternalSyntheticLambda38;
import com.xpinc.soma.modals.databinding.SomaModalDialogBinding;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.Style;
import com.xpinc.soma.utils.StyleTextExtensionKt;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedTypeKt;
import o.ICustomTabsCallback;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u0003J\u001f\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u0015\u0010\u001fJ\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020 H\u0002¢\u0006\u0004\b\u0017\u0010!J\u001f\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\"H\u0002¢\u0006\u0004\b\u001a\u0010#R\u001b\u0010\u0017\u001a\u00020$8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010%\u001a\u0004\b\u0017\u0010&R\u0016\u0010\u001a\u001a\u00020'8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0014\u0010("}, d2 = {"Lbr/com/xpinc/preferencecenter/categories/presentation/PreferenceCenterCategoriesActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "ToggleMessageCompanion", "onBackPressed", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "WakelockPlusApiCompanion", "ColorUtils", "ToggleMessage", "WakelockPlusApi", "IsEnabledMessage", "IsEnabledMessageCompanion", "Lbr/com/xpinc/preferencecenter/categories/domain/model/PreferenceCenterCategoriesVO;", "ColorUtilsCompanion", "(Lbr/com/xpinc/preferencecenter/categories/domain/model/PreferenceCenterCategoriesVO;)V", "Lbr/com/xpinc/preferencecenter/core/domain/model/PreferenceCenterModal;", "FlutterError", "(Lbr/com/xpinc/preferencecenter/core/domain/model/PreferenceCenterModal;)V", "Messages_gKt", "", "p1", "(ZI)V", "", "(Ljava/lang/String;)V", "Lcom/xpinc/soma/alerts/SomaAlert$Mode$Type;", "(Ljava/lang/String;Lcom/xpinc/soma/alerts/SomaAlert$Mode$Type;)V", "Lbr/com/xpinc/preferencecenter/categories/presentation/PreferenceCenterCategoriesViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "()Lbr/com/xpinc/preferencecenter/categories/presentation/PreferenceCenterCategoriesViewModel;", "Lbr/com/xpinc/preferencecenter/databinding/PreferenceCenterCategoriesActivityBinding;", "Lbr/com/xpinc/preferencecenter/databinding/PreferenceCenterCategoriesActivityBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PreferenceCenterCategoriesActivity extends BaseMvvmActivity {
    private static int[] ColorUtils;
    static final /* synthetic */ KProperty<Object>[] FlutterError;
    private static int ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private PreferenceCenterCategoriesActivityBinding FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ViewModelDelegate ColorUtilsCompanion;
    private static final byte[] $$c = {97, 113, 109, -41};
    private static final int $$d = 225;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {48, 116, 125, 49, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 69;
    private static int WakelockPlusApi = 0;
    private static int ColorUtilsCompanion = 0;
    private static int ToggleMessage = 1;

    private static String $$e(int i, short s, int i2) {
        int i3 = (i * 8) + 103;
        int i4 = s * 3;
        byte[] bArr = $$c;
        int i5 = 3 - (i2 * 4);
        byte[] bArr2 = new byte[i4 + 1];
        int i6 = -1;
        if (bArr == null) {
            i3 = i4 + i3;
        }
        while (true) {
            i6++;
            i5++;
            bArr2[i6] = (byte) i3;
            if (i6 == i4) {
                return new String(bArr2, 0);
            }
            i3 += bArr[i5];
        }
    }

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i2;
        int i8 = ~i;
        int i9 = (~(i7 | i8)) | i5;
        int i10 = ~(i2 | i);
        int i11 = i9 | i10;
        int i12 = ~i5;
        int i13 = (~(i12 | i)) | (~(i12 | i2)) | i10;
        int i14 = (~(i7 | i)) | (~(i8 | i2));
        int i15 = i2 + i + i6 + (1040777104 * i4) + ((-1861505373) * i3);
        int i16 = i15 * i15;
        int i17 = (i2 * (-1036928585)) + 527892480 + ((-1036928585) * i) + ((-562525036) * i11) + (562525036 * i13) + ((-281262518) * i14) + ((-1318191104) * i6) + (1608515584 * i4) + ((-1123418112) * i3) + ((-2114519040) * i16);
        int i18 = (i2 * 1703033811) + 1712528133 + (i * 1703033811) + (i11 * 1508) + (i13 * (-1508)) + (i14 * 754) + (i6 * 1703034565) + (i4 * (-2114876976)) + (i3 * 1880022383) + (i16 * (-720175104));
        switch (i17 + (i18 * i18 * (-739180544))) {
            case 1:
                return IsEnabledMessage(objArr);
            case 2:
                return FlutterError(objArr);
            case 3:
                return ColorUtilsCompanion(objArr);
            case 4:
                return IsEnabledMessageCompanion(objArr);
            case 5:
                return Messages_gKt(objArr);
            case 6:
                return ToggleMessage(objArr);
            default:
                return ColorUtils(objArr);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r6, byte r7, byte r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesActivity.$$a
            int r6 = r6 * 3
            int r6 = 37 - r6
            int r7 = r7 * 3
            int r7 = r7 + 67
            int r8 = r8 + 10
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r8
            r5 = r2
            goto L26
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r7
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r8) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L24:
            r3 = r0[r6]
        L26:
            int r3 = -r3
            int r7 = r7 + r3
            int r6 = r6 + 1
            r3 = r5
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesActivity.a(int, byte, byte, java.lang.Object[]):void");
    }

    public PreferenceCenterCategoriesActivity() {
        final PreferenceCenterCategoriesActivity preferenceCenterCategoriesActivity = this;
        this.ColorUtilsCompanion = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(PreferenceCenterCategoriesViewModel.class), preferenceCenterCategoriesActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesActivity$special$$inlined$appViewModel$1
            private static int ColorUtils = 1;
            private static int FlutterError;

            private DaggerViewModelFactory ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = FlutterError + 17;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = preferenceCenterCategoriesActivity.getVmFactory();
                int i4 = ColorUtils + 77;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return vmFactory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 7;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    ColorUtilsCompanion();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                DaggerViewModelFactory daggerViewModelFactoryColorUtilsCompanion = ColorUtilsCompanion();
                int i3 = FlutterError + 99;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 75 / 0;
                }
                return daggerViewModelFactoryColorUtilsCompanion;
            }
        });
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        PreferenceCenterCategoriesActivity preferenceCenterCategoriesActivity = (PreferenceCenterCategoriesActivity) objArr[0];
        PreferenceCenterCategoriesVO preferenceCenterCategoriesVO = (PreferenceCenterCategoriesVO) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Object[] objArr2 = {preferenceCenterCategoriesActivity, preferenceCenterCategoriesVO};
            IsEnabledMessage(-1965525186, 1965525190, NewCapturedTypeKt.IsEnabledMessage(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(16) + 772028541, NewCapturedTypeKt.IsEnabledMessage(), objArr2, (-289879711) + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.exo_download_paused_for_wifi).substring(0, 10).length());
            obj.hashCode();
            throw null;
        }
        IsEnabledMessage(-1965525186, 1965525190, NewCapturedTypeKt.IsEnabledMessage(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(16) + 772028541, NewCapturedTypeKt.IsEnabledMessage(), new Object[]{preferenceCenterCategoriesActivity, preferenceCenterCategoriesVO}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.exo_download_paused_for_wifi).substring(0, 10).length() - 289879711);
        int i3 = ToggleMessage + 39;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 54 / 0;
        }
        return null;
    }

    static {
        ToggleMessageCompanion = 1;
        FlutterError();
        FlutterError = new KProperty[]{Reflection.property1(new PropertyReference1Impl(PreferenceCenterCategoriesActivity.class, "vm", "getVm()Lbr/com/xpinc/preferencecenter/categories/presentation/PreferenceCenterCategoriesViewModel;", 0))};
        int i = WakelockPlusApi + 43;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public final PreferenceCenterCategoriesViewModel ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        PreferenceCenterCategoriesViewModel preferenceCenterCategoriesViewModel = (PreferenceCenterCategoriesViewModel) this.ColorUtilsCompanion.FlutterError(this, FlutterError[0]);
        int i4 = ColorUtilsCompanion + 51;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return preferenceCenterCategoriesViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        super.onCreate(p0);
        getLifecycle().addObserver(ColorUtilsCompanion());
        PreferenceCenterCategoriesActivityBinding preferenceCenterCategoriesActivityBinding = (PreferenceCenterCategoriesActivityBinding) DataBindingUtil.setContentView(this, br.com.xpinc.preferencecenter.R.layout.ToggleMessageCompanion);
        this.FlutterError = preferenceCenterCategoriesActivityBinding;
        PreferenceCenterCategoriesActivityBinding preferenceCenterCategoriesActivityBinding2 = null;
        if (preferenceCenterCategoriesActivityBinding == null) {
            int i2 = ToggleMessage + 23;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            preferenceCenterCategoriesActivityBinding = null;
        }
        preferenceCenterCategoriesActivityBinding.setLifecycleOwner(this);
        PreferenceCenterCategoriesActivityBinding preferenceCenterCategoriesActivityBinding3 = this.FlutterError;
        if (preferenceCenterCategoriesActivityBinding3 == null) {
            int i3 = ToggleMessage + 65;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            preferenceCenterCategoriesActivityBinding2 = preferenceCenterCategoriesActivityBinding3;
        }
        preferenceCenterCategoriesActivityBinding2.IsEnabledMessage(ColorUtilsCompanion());
        ToggleMessageCompanion();
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ToggleMessage();
            Messages_gKt();
            WakelockPlusApi();
            IsEnabledMessage();
            IsEnabledMessage(-1030547518, 1030547518, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_hour_suffix).substring(0, 4).length() - 177842700, NewCapturedTypeKt.IsEnabledMessage(), new Object[]{this}, NewCapturedTypeKt.IsEnabledMessage());
            int i3 = ColorUtilsCompanion + 65;
            ToggleMessage = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            return;
        }
        ToggleMessage();
        Messages_gKt();
        WakelockPlusApi();
        IsEnabledMessage();
        IsEnabledMessage(-1030547518, 1030547518, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_hour_suffix).substring(0, 4).length() - 177842700, NewCapturedTypeKt.IsEnabledMessage(), new Object[]{this}, NewCapturedTypeKt.IsEnabledMessage());
        throw null;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        int i = 2 % 2;
        if (!(!ColorUtilsCompanion().Messages_gKt())) {
            return;
        }
        int i2 = ColorUtilsCompanion + 23;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onBackPressed();
        if (i3 == 0) {
            int i4 = 40 / 0;
        }
        int i5 = ColorUtilsCompanion + 45;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onOptionsItemSelected(android.view.MenuItem r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesActivity.ToggleMessage
            int r1 = r1 + 17
            int r2 = r1 % 128
            br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesActivity.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r2 = 16908332(0x102002c, float:2.3877352E-38)
            java.lang.String r3 = ""
            if (r1 == 0) goto L1f
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            int r1 = r5.getItemId()
            int r3 = r0 / 0
            if (r1 != r2) goto L35
            goto L28
        L1f:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            int r1 = r5.getItemId()
            if (r1 != r2) goto L35
        L28:
            r4.onBackPressed()
            int r1 = br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesActivity.ToggleMessage
            int r1 = r1 + 99
            int r2 = r1 % 128
            br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesActivity.ColorUtilsCompanion = r2
        L33:
            int r1 = r1 % r0
            goto L49
        L35:
            java.lang.Class r1 = r4.getClass()
            kotlin.reflect.KClass r1 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r1)
            r1.getSimpleName()
            int r1 = br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesActivity.ColorUtilsCompanion
            int r1 = r1 + 7
            int r2 = r1 % 128
            br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesActivity.ToggleMessage = r2
            goto L33
        L49:
            boolean r5 = super.onOptionsItemSelected(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesActivity.onOptionsItemSelected(android.view.MenuItem):boolean");
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        if (!NotificationManagerCompat.FlutterError(this).ColorUtils()) {
            int i2 = ToggleMessage + 61;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            ColorUtils();
            if (i3 != 0) {
                throw null;
            }
        }
        int i4 = ToggleMessage + 79;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final void ColorUtils(PreferenceCenterCategoriesActivity preferenceCenterCategoriesActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(preferenceCenterCategoriesActivity, "");
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        String packageName = preferenceCenterCategoriesActivity.getPackageName();
        StringBuilder sb = new StringBuilder("package:");
        sb.append(packageName);
        intent.setData(Uri.parse(sb.toString()));
        preferenceCenterCategoriesActivity.startActivity(intent);
        int i2 = ToggleMessage + 83;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final void FlutterError(DialogInterface dialogInterface) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        dialogInterface.dismiss();
        if (i3 == 0) {
            int i4 = 69 / 0;
        }
        int i5 = ColorUtilsCompanion + 51;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 43 / 0;
        }
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        AlertDialog.Builder builder = new AlertDialog.Builder(this, br.com.xpinc.preferencecenter.R.style.ColorUtilsCompanion);
        builder.setTitle(br.com.xpinc.preferencecenter.R.string.WakelockPlusApiCompanion).setMessage(getString(br.com.xpinc.preferencecenter.R.string.ToggleMessage)).setCancelable(true).setPositiveButton(getString(br.com.xpinc.preferencecenter.R.string.IsEnabledMessageCompanion), new DialogInterface.OnClickListener() { // from class: br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesActivity$$ExternalSyntheticLambda2
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                int i3 = 2 % 2;
                int i4 = FlutterError + 111;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                PreferenceCenterCategoriesActivity.FlutterError(this.ColorUtils);
                int i6 = IsEnabledMessageCompanion + 95;
                FlutterError = i6 % 128;
                if (i6 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }).setNegativeButton(getString(br.com.xpinc.preferencecenter.R.string.Messages_gKt), new DialogInterface.OnClickListener() { // from class: br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesActivity$$ExternalSyntheticLambda3
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                int i3 = 2 % 2;
                int i4 = FlutterError + 25;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                PreferenceCenterCategoriesActivity.IsEnabledMessage(dialogInterface);
                if (i5 != 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                int i6 = IsEnabledMessageCompanion + 91;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
            }
        });
        AlertDialog alertDialogCreate = builder.create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "");
        alertDialogCreate.show();
        int i2 = ColorUtilsCompanion + 19;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 83 / 0;
        }
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PreferenceCenterCategoriesActivityBinding preferenceCenterCategoriesActivityBinding = this.FlutterError;
        PreferenceCenterCategoriesActivityBinding preferenceCenterCategoriesActivityBinding2 = null;
        if (preferenceCenterCategoriesActivityBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            preferenceCenterCategoriesActivityBinding = null;
        }
        setSupportActionBar(preferenceCenterCategoriesActivityBinding.WakelockPlusApiCompanion);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.ColorUtilsCompanion(true);
        }
        PreferenceCenterCategoriesActivityBinding preferenceCenterCategoriesActivityBinding3 = this.FlutterError;
        if (preferenceCenterCategoriesActivityBinding3 == null) {
            int i4 = ColorUtilsCompanion + 67;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            preferenceCenterCategoriesActivityBinding2 = preferenceCenterCategoriesActivityBinding3;
        }
        SomaToolbar.setBackEnabled$default(preferenceCenterCategoriesActivityBinding2.WakelockPlusApiCompanion, this, true, null, 4, null);
        int i6 = ToggleMessage + 115;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 34 / 0;
        }
    }

    private final void WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        PreferenceCenterCategoriesActivityBinding preferenceCenterCategoriesActivityBinding = null;
        if (i2 % 2 == 0) {
            preferenceCenterCategoriesActivityBinding.hashCode();
            throw null;
        }
        PreferenceCenterCategoriesActivityBinding preferenceCenterCategoriesActivityBinding2 = this.FlutterError;
        if (preferenceCenterCategoriesActivityBinding2 == null) {
            int i4 = i3 + 91;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            preferenceCenterCategoriesActivityBinding = preferenceCenterCategoriesActivityBinding2;
        }
        RecyclerView recyclerView = preferenceCenterCategoriesActivityBinding.Messages_gKt;
        Context context = recyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        recyclerView.addItemDecoration(new ItemDecorationDivider(ContextExtensionKt.IsEnabledMessageCompanion(context, br.com.xpinc.preferencecenter.R.drawable.ColorUtils)));
        recyclerView.setAdapter(new PreferenceCenterCategoriesAdapter(new PreferenceCenterCategoriesActivity$setupRecyclerView$1$1(ColorUtilsCompanion())));
    }

    private static final Unit IsEnabledMessageCompanion(PreferenceCenterCategoriesActivity preferenceCenterCategoriesActivity, CheckBoxDataVO checkBoxDataVO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(preferenceCenterCategoriesActivity, "");
        preferenceCenterCategoriesActivity.IsEnabledMessageCompanion(checkBoxDataVO.isChecked(), checkBoxDataVO.getIcon());
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 71;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static void b(int i, int[] iArr, Object[] objArr) throws Throwable {
        int length;
        int[] iArr2;
        int i2;
        int[] iArr3;
        int length2;
        int[] iArr4;
        int i3;
        int i4 = 2;
        int i5 = 2 % 2;
        ICustomTabsCallback iCustomTabsCallback = new ICustomTabsCallback();
        char[] cArr = new char[4];
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr5 = ColorUtils;
        int i6 = 503835884;
        int i7 = 1;
        int i8 = 0;
        if (iArr5 != null) {
            int i9 = $11 + 97;
            $10 = i9 % 128;
            if (i9 % 2 != 0) {
                length2 = iArr5.length;
                iArr4 = new int[length2];
                i3 = 1;
            } else {
                length2 = iArr5.length;
                iArr4 = new int[length2];
                i3 = 0;
            }
            while (i3 < length2) {
                int i10 = $11 + 119;
                $10 = i10 % 128;
                if (i10 % i4 != 0) {
                    try {
                        Object[] objArr2 = new Object[1];
                        objArr2[i8] = Integer.valueOf(iArr5[i3]);
                        Object objColorUtils = ICustomTabsService.ColorUtils(i6);
                        if (objColorUtils == null) {
                            byte b = (byte) i8;
                            byte b2 = b;
                            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - (ExpandableListView.getPackedPositionForChild(i8, i8) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(i8, i8) == 0L ? 0 : -1))), TextUtils.indexOf((CharSequence) "", '0') + 2886, Process.getGidForName("") + 42, -441159384, false, $$e(b, b2, b2), new Class[]{Integer.TYPE});
                        }
                        iArr4[i3] = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
                        i3--;
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                } else {
                    try {
                        Object[] objArr3 = {Integer.valueOf(iArr5[i3])};
                        Object objColorUtils2 = ICustomTabsService.ColorUtils(503835884);
                        if (objColorUtils2 == null) {
                            byte b3 = (byte) 0;
                            byte b4 = b3;
                            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1), 2885 - ((Process.getThreadPriority(0) + 20) >> 6), 41 - Color.green(0), -441159384, false, $$e(b3, b4, b4), new Class[]{Integer.TYPE});
                        }
                        iArr4[i3] = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
                        i3++;
                    } catch (Throwable th2) {
                        Throwable cause2 = th2.getCause();
                        if (cause2 == null) {
                            throw th2;
                        }
                        throw cause2;
                    }
                }
                int i11 = $10 + 57;
                $11 = i11 % 128;
                int i12 = i11 % 2;
                i4 = 2;
                i6 = 503835884;
                i8 = 0;
            }
            iArr5 = iArr4;
        }
        int length3 = iArr5.length;
        int[] iArr6 = new int[length3];
        int[] iArr7 = ColorUtils;
        if (iArr7 != null) {
            int i13 = $10 + 27;
            $11 = i13 % 128;
            if (i13 % 2 == 0) {
                length = iArr7.length;
                iArr2 = new int[length];
                i2 = 1;
            } else {
                length = iArr7.length;
                iArr2 = new int[length];
                i2 = 0;
            }
            while (i2 < length) {
                try {
                    Object[] objArr4 = new Object[i7];
                    objArr4[0] = Integer.valueOf(iArr7[i2]);
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(503835884);
                    if (objColorUtils3 == null) {
                        byte b5 = (byte) 0;
                        byte b6 = b5;
                        iArr3 = iArr7;
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) View.MeasureSpec.getMode(0), 2885 - KeyEvent.keyCodeFromString(""), TextUtils.getCapsMode("", 0, 0) + 41, -441159384, false, $$e(b5, b6, b6), new Class[]{Integer.TYPE});
                    } else {
                        iArr3 = iArr7;
                    }
                    iArr2[i2] = ((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue();
                    i2++;
                    iArr7 = iArr3;
                    i7 = 1;
                } catch (Throwable th3) {
                    Throwable cause3 = th3.getCause();
                    if (cause3 == null) {
                        throw th3;
                    }
                    throw cause3;
                }
            }
            iArr7 = iArr2;
        }
        char c = 0;
        System.arraycopy(iArr7, 0, iArr6, 0, length3);
        iCustomTabsCallback.ColorUtilsCompanion = 0;
        while (iCustomTabsCallback.ColorUtilsCompanion < iArr.length) {
            cArr[c] = (char) (iArr[iCustomTabsCallback.ColorUtilsCompanion] >> 16);
            cArr[1] = (char) iArr[iCustomTabsCallback.ColorUtilsCompanion];
            cArr[2] = (char) (iArr[iCustomTabsCallback.ColorUtilsCompanion + 1] >> 16);
            cArr[3] = (char) iArr[iCustomTabsCallback.ColorUtilsCompanion + 1];
            iCustomTabsCallback.FlutterError = (cArr[0] << 16) + cArr[1];
            iCustomTabsCallback.IsEnabledMessageCompanion = (cArr[2] << 16) + cArr[3];
            ICustomTabsCallback.IsEnabledMessageCompanion(iArr6);
            for (int i14 = 0; i14 < 16; i14++) {
                iCustomTabsCallback.FlutterError ^= iArr6[i14];
                Object[] objArr5 = {iCustomTabsCallback, Integer.valueOf(ICustomTabsCallback.IsEnabledMessageCompanion(iCustomTabsCallback.FlutterError)), iCustomTabsCallback, iCustomTabsCallback};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(1963206936);
                if (objColorUtils4 == null) {
                    char absoluteGravity = (char) Gravity.getAbsoluteGravity(0, 0);
                    int iLastIndexOf = TextUtils.lastIndexOf("", '0', 0) + 3548;
                    int packedPositionType = ExpandableListView.getPackedPositionType(0L) + 21;
                    byte b7 = (byte) ($$d & 7);
                    byte b8 = (byte) (b7 - 1);
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion(absoluteGravity, iLastIndexOf, packedPositionType, -1900563236, false, $$e(b7, b8, b8), new Class[]{Object.class, Integer.TYPE, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objColorUtils4).invoke(null, objArr5)).intValue();
                iCustomTabsCallback.FlutterError = iCustomTabsCallback.IsEnabledMessageCompanion;
                iCustomTabsCallback.IsEnabledMessageCompanion = iIntValue;
            }
            int i15 = iCustomTabsCallback.FlutterError;
            iCustomTabsCallback.FlutterError = iCustomTabsCallback.IsEnabledMessageCompanion;
            iCustomTabsCallback.IsEnabledMessageCompanion = i15;
            iCustomTabsCallback.IsEnabledMessageCompanion ^= iArr6[16];
            iCustomTabsCallback.FlutterError ^= iArr6[17];
            int i16 = iCustomTabsCallback.FlutterError;
            int i17 = iCustomTabsCallback.IsEnabledMessageCompanion;
            cArr[0] = (char) (iCustomTabsCallback.FlutterError >>> 16);
            cArr[1] = (char) iCustomTabsCallback.FlutterError;
            cArr[2] = (char) (iCustomTabsCallback.IsEnabledMessageCompanion >>> 16);
            cArr[3] = (char) iCustomTabsCallback.IsEnabledMessageCompanion;
            ICustomTabsCallback.IsEnabledMessageCompanion(iArr6);
            cArr2[iCustomTabsCallback.ColorUtilsCompanion * 2] = cArr[0];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 1] = cArr[1];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 2] = cArr[2];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 3] = cArr[3];
            Object[] objArr6 = {iCustomTabsCallback, iCustomTabsCallback};
            Object objColorUtils5 = ICustomTabsService.ColorUtils(-1478229478);
            if (objColorUtils5 == null) {
                objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1), (ViewConfiguration.getScrollBarSize() >> 8) + 132, 24 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 1549246430, false, "n", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils5).invoke(null, objArr6);
            int i18 = $10 + 29;
            $11 = i18 % 128;
            int i19 = i18 % 2;
            c = 0;
        }
        objArr[0] = new String(cArr2, 0, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit IsEnabledMessageCompanion(br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesActivity r3, br.com.xpinc.preferencecenter.categories.presentation.CategoriesActions r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
            boolean r2 = r4 instanceof br.com.xpinc.preferencecenter.categories.presentation.CategoriesActions.ShowModalConfirmSaving
            if (r2 == 0) goto L44
            int r1 = br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesActivity.ColorUtilsCompanion
            int r1 = r1 + 3
            int r2 = r1 % 128
            br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesActivity.ToggleMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L29
            r0 = r3
            android.content.Context r0 = (android.content.Context) r0
            androidx.core.app.NotificationManagerCompat r0 = androidx.core.app.NotificationManagerCompat.FlutterError(r0)
            boolean r0 = r0.ColorUtils()
            r1 = 21
            int r1 = r1 / 0
            if (r0 != 0) goto L3a
            goto L36
        L29:
            r0 = r3
            android.content.Context r0 = (android.content.Context) r0
            androidx.core.app.NotificationManagerCompat r0 = androidx.core.app.NotificationManagerCompat.FlutterError(r0)
            boolean r0 = r0.ColorUtils()
            if (r0 != 0) goto L3a
        L36:
            r3.ColorUtils()
            goto La0
        L3a:
            br.com.xpinc.preferencecenter.categories.presentation.CategoriesActions$ShowModalConfirmSaving r4 = (br.com.xpinc.preferencecenter.categories.presentation.CategoriesActions.ShowModalConfirmSaving) r4
            br.com.xpinc.preferencecenter.core.domain.model.PreferenceCenterModal r4 = r4.ColorUtils()
            r3.FlutterError(r4)
            goto La0
        L44:
            boolean r2 = r4 instanceof br.com.xpinc.preferencecenter.categories.presentation.CategoriesActions.SavingChangesSuccess
            if (r2 == 0) goto L57
            int r4 = br.com.xpinc.preferencecenter.R.string.IsEnabledMessage
            java.lang.String r4 = r3.getString(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r1)
            com.xpinc.soma.alerts.SomaAlert$Mode$Type r0 = com.xpinc.soma.alerts.SomaAlert.Mode.Type.IsEnabledMessageCompanion
            r3.FlutterError(r4, r0)
            goto La0
        L57:
            boolean r2 = r4 instanceof br.com.xpinc.preferencecenter.categories.presentation.CategoriesActions.SavingChangesError
            r2 = r2 ^ 1
            if (r2 == 0) goto L92
            boolean r1 = r4 instanceof br.com.xpinc.preferencecenter.categories.presentation.CategoriesActions.NavigateTo
            if (r1 == 0) goto L6b
            br.com.xpinc.preferencecenter.categories.presentation.CategoriesActions$NavigateTo r4 = (br.com.xpinc.preferencecenter.categories.presentation.CategoriesActions.NavigateTo) r4
            java.lang.String r4 = r4.IsEnabledMessageCompanion()
            r3.ColorUtilsCompanion(r4)
            goto La0
        L6b:
            boolean r4 = r4 instanceof br.com.xpinc.preferencecenter.categories.presentation.CategoriesActions.FinishActivity
            if (r4 == 0) goto L86
            int r4 = br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesActivity.ColorUtilsCompanion
            int r4 = r4 + 67
            int r1 = r4 % 128
            br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesActivity.ToggleMessage = r1
            int r4 = r4 % r0
            if (r4 != 0) goto L82
            r3.finish()
            r3 = 99
            int r3 = r3 / 0
            goto La0
        L82:
            r3.finish()
            goto La0
        L86:
            java.lang.Class r3 = r3.getClass()
            kotlin.reflect.KClass r3 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r3)
            r3.getSimpleName()
            goto La0
        L92:
            int r4 = br.com.xpinc.preferencecenter.R.string.ColorUtils
            java.lang.String r4 = r3.getString(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r1)
            com.xpinc.soma.alerts.SomaAlert$Mode$Type r0 = com.xpinc.soma.alerts.SomaAlert.Mode.Type.ColorUtilsCompanion
            r3.FlutterError(r4, r0)
        La0:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesActivity.IsEnabledMessageCompanion(br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesActivity, br.com.xpinc.preferencecenter.categories.presentation.CategoriesActions):kotlin.Unit");
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        Object[] objArr = {ColorUtilsCompanion()};
        MutableLiveData mutableLiveData = (MutableLiveData) PreferenceCenterCategoriesViewModel.FlutterError(zzga.ColorUtils(), zzga.ColorUtils(), -1022258741, objArr, zzga.ColorUtils(), 1022258746, zzga.ColorUtils());
        PreferenceCenterCategoriesActivity preferenceCenterCategoriesActivity = this;
        mutableLiveData.observe(preferenceCenterCategoriesActivity, new SafeObserver(new PreferenceCenterCategoriesActivity$bindObservers$1(this)));
        Object[] objArr2 = {ColorUtilsCompanion()};
        ((MutableLiveData) PreferenceCenterCategoriesViewModel.FlutterError(zzga.ColorUtils(), zzga.ColorUtils(), -1812689779, objArr2, zzga.ColorUtils(), 1812689779, zzga.ColorUtils())).observe(preferenceCenterCategoriesActivity, new SafeObserver(new Function1() { // from class: br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesActivity$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 119;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    PreferenceCenterCategoriesActivity.ColorUtils(this.IsEnabledMessage, (CheckBoxDataVO) obj);
                    throw null;
                }
                Unit unitColorUtils = PreferenceCenterCategoriesActivity.ColorUtils(this.IsEnabledMessage, (CheckBoxDataVO) obj);
                int i4 = ColorUtilsCompanion + 89;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return unitColorUtils;
                }
                throw null;
            }
        }));
        ColorUtilsCompanion().IsEnabledMessage().observe(preferenceCenterCategoriesActivity, new SafeObserver(new Function1() { // from class: br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesActivity$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 87;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = PreferenceCenterCategoriesActivity.ColorUtils(this.ColorUtils, (CategoriesActions) obj);
                int i5 = ColorUtilsCompanion + 37;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        }));
        ColorUtilsCompanion().ColorUtilsCompanion().observe(preferenceCenterCategoriesActivity, new SafeObserver(new Function1() { // from class: br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesActivity$$ExternalSyntheticLambda7
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 109;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = PreferenceCenterCategoriesActivity.ColorUtilsCompanion(this.IsEnabledMessage, (Integer) obj);
                int i5 = IsEnabledMessageCompanion + 49;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitColorUtilsCompanion;
                }
                throw null;
            }
        }));
        int i2 = ToggleMessage + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b A[PHI: r1
      0x002b: PHI (r1v6 int) = (r1v5 int), (r1v10 int) binds: [B:8:0x0029, B:5:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtils(br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesActivity r4, java.lang.Integer r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesActivity.ColorUtilsCompanion
            int r1 = r1 + 105
            int r2 = r1 % 128
            br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesActivity.ToggleMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            br.com.xpinc.preferencecenter.categories.presentation.FlipperState r1 = br.com.xpinc.preferencecenter.categories.presentation.FlipperState.ColorUtils
            int r1 = r1.FlutterError()
            r2 = 17
            int r2 = r2 / 0
            if (r5 == 0) goto L31
            goto L2b
        L20:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            br.com.xpinc.preferencecenter.categories.presentation.FlipperState r1 = br.com.xpinc.preferencecenter.categories.presentation.FlipperState.ColorUtils
            int r1 = r1.FlutterError()
            if (r5 == 0) goto L31
        L2b:
            int r2 = r5.intValue()
            if (r2 == r1) goto L4b
        L31:
            br.com.xpinc.preferencecenter.categories.presentation.FlipperState r1 = br.com.xpinc.preferencecenter.categories.presentation.FlipperState.IsEnabledMessage
            int r1 = r1.FlutterError()
            if (r5 == 0) goto L5c
            int r2 = br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesActivity.ToggleMessage
            int r2 = r2 + 121
            int r3 = r2 % 128
            br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesActivity.ColorUtilsCompanion = r3
            int r2 = r2 % r0
            if (r2 != 0) goto L57
            int r5 = r5.intValue()
            if (r5 == r1) goto L4b
            goto L5c
        L4b:
            int r5 = br.com.xpinc.preferencecenter.R.string.ColorUtilsCompanion
            java.lang.String r5 = r4.getString(r5)
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            r4.setTitle(r5)
            goto L67
        L57:
            r5.intValue()
            r4 = 0
            throw r4
        L5c:
            java.lang.Class r4 = r4.getClass()
            kotlin.reflect.KClass r4 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r4)
            r4.getSimpleName()
        L67:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesActivity.ColorUtils(br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesActivity, java.lang.Integer):kotlin.Unit");
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        final PreferenceCenterCategoriesActivity preferenceCenterCategoriesActivity = (PreferenceCenterCategoriesActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PreferenceCenterCategoriesActivityBinding preferenceCenterCategoriesActivityBinding = preferenceCenterCategoriesActivity.FlutterError;
        if (preferenceCenterCategoriesActivityBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ToggleMessage + 45;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            preferenceCenterCategoriesActivityBinding = null;
        }
        preferenceCenterCategoriesActivityBinding.ColorUtilsCompanion.IsEnabledMessageCompanion.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesActivity$$ExternalSyntheticLambda4
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessageCompanion + 21;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                PreferenceCenterCategoriesActivity.FlutterError(this.FlutterError, z);
                if (i8 != 0) {
                    throw null;
                }
            }
        });
        return null;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        PreferenceCenterCategoriesActivity preferenceCenterCategoriesActivity = (PreferenceCenterCategoriesActivity) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        int i = 2 % 2;
        int i2 = ToggleMessage + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(preferenceCenterCategoriesActivity, "");
        Object[] objArr2 = {preferenceCenterCategoriesActivity.ColorUtilsCompanion(), Boolean.valueOf(zBooleanValue)};
        PreferenceCenterCategoriesViewModel.FlutterError(zzga.ColorUtils(), zzga.ColorUtils(), -492190877, objArr2, zzga.ColorUtils(), 492190881, zzga.ColorUtils());
        preferenceCenterCategoriesActivity.WakelockPlusApiCompanion();
        int i4 = ToggleMessage + 13;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 39 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        String strIsEnabledMessage;
        Boolean boolIsEnabled;
        PreferenceCenterCategoriesActivity preferenceCenterCategoriesActivity = (PreferenceCenterCategoriesActivity) objArr[0];
        PreferenceCenterCategoriesVO preferenceCenterCategoriesVO = (PreferenceCenterCategoriesVO) objArr[1];
        int i = 2 % 2;
        List<PreferenceCenterCategory> categories = preferenceCenterCategoriesVO.getCategories();
        if (categories != null) {
            int i2 = ColorUtilsCompanion + 53;
            int i3 = i2 % 128;
            ToggleMessage = i3;
            int i4 = i2 % 2;
            PreferenceCenterCategoriesActivityBinding preferenceCenterCategoriesActivityBinding = preferenceCenterCategoriesActivity.FlutterError;
            if (preferenceCenterCategoriesActivityBinding == null) {
                int i5 = i3 + 99;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                preferenceCenterCategoriesActivityBinding = null;
            }
            RecyclerView.Adapter adapter = preferenceCenterCategoriesActivityBinding.Messages_gKt.getAdapter();
            PreferenceCenterCategoriesAdapter preferenceCenterCategoriesAdapter = adapter instanceof PreferenceCenterCategoriesAdapter ? (PreferenceCenterCategoriesAdapter) adapter : null;
            if (preferenceCenterCategoriesAdapter != null) {
                preferenceCenterCategoriesAdapter.IsEnabledMessage(categories);
            }
        }
        PreferenceCenterCategoriesViewModel preferenceCenterCategoriesViewModelColorUtilsCompanion = preferenceCenterCategoriesActivity.ColorUtilsCompanion();
        PreferenceCenterSelectAll selectAll = preferenceCenterCategoriesVO.getSelectAll();
        PreferenceCenterCategoriesViewModel.FlutterError(zzga.ColorUtils(), zzga.ColorUtils(), -492190877, new Object[]{preferenceCenterCategoriesViewModelColorUtilsCompanion, Boolean.valueOf((selectAll == null || (boolIsEnabled = selectAll.isEnabled()) == null) ? false : boolIsEnabled.booleanValue())}, zzga.ColorUtils(), 492190881, zzga.ColorUtils());
        preferenceCenterCategoriesActivity.setTitle(preferenceCenterCategoriesVO.getScreenTitle());
        PreferenceCenterCategoriesActivityBinding preferenceCenterCategoriesActivityBinding2 = preferenceCenterCategoriesActivity.FlutterError;
        if (preferenceCenterCategoriesActivityBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            preferenceCenterCategoriesActivityBinding2 = null;
        }
        preferenceCenterCategoriesActivityBinding2.ToggleMessageCompanion.setText(preferenceCenterCategoriesVO.getDescription());
        PreferenceCenterCategoriesActivityBinding preferenceCenterCategoriesActivityBinding3 = preferenceCenterCategoriesActivity.FlutterError;
        if (preferenceCenterCategoriesActivityBinding3 == null) {
            int i7 = ColorUtilsCompanion + 115;
            ToggleMessage = i7 % 128;
            int i8 = i7 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            preferenceCenterCategoriesActivityBinding3 = null;
        }
        SomaTextView somaTextView = preferenceCenterCategoriesActivityBinding3.ColorUtilsCompanion.ColorUtils;
        PreferenceCenterSelectAll selectAll2 = preferenceCenterCategoriesVO.getSelectAll();
        if (selectAll2 == null || (strIsEnabledMessage = selectAll2.getTitle()) == null) {
            strIsEnabledMessage = com.xpinc.soma.utils.ContextExtensionKt.IsEnabledMessage(preferenceCenterCategoriesActivity);
            int i9 = ColorUtilsCompanion + 45;
            ToggleMessage = i9 % 128;
            int i10 = i9 % 2;
        }
        somaTextView.setText(strIsEnabledMessage);
        return null;
    }

    private static final Unit IsEnabledMessage(PreferenceCenterCategoriesActivity preferenceCenterCategoriesActivity, SomaModalDialog somaModalDialog) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(preferenceCenterCategoriesActivity, "");
        Intrinsics.checkNotNullParameter(somaModalDialog, "");
        preferenceCenterCategoriesActivity.ColorUtilsCompanion().WakelockPlusApi();
        somaModalDialog.dismiss();
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 81;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit ColorUtilsCompanion(PreferenceCenterCategoriesActivity preferenceCenterCategoriesActivity, SomaModalDialog somaModalDialog) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(preferenceCenterCategoriesActivity, "");
        Intrinsics.checkNotNullParameter(somaModalDialog, "");
        preferenceCenterCategoriesActivity.ColorUtilsCompanion().WakelockPlusApiCompanion();
        somaModalDialog.dismiss();
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 47;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void FlutterError(PreferenceCenterModal p0) {
        SpannableStringBuilder spannableStringBuilderIsEnabledMessage;
        int i = 2 % 2;
        final SomaModalDialog somaModalDialog = new SomaModalDialog(this, 0, 0, 6, null);
        String title = p0.getTitle();
        somaModalDialog.ICustomTabsService = title;
        SomaModalDialog$$ExternalSyntheticLambda0 somaModalDialog$$ExternalSyntheticLambda0 = new SomaModalDialog$$ExternalSyntheticLambda0(title);
        SomaModalDialogBinding somaModalDialogBinding = somaModalDialog.ColorUtilsCompanion;
        SomaModalDialogBinding somaModalDialogBinding2 = null;
        if (somaModalDialogBinding != null) {
            if (somaModalDialogBinding == null) {
                int i2 = ColorUtilsCompanion + 29;
                ToggleMessage = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding = null;
            }
            somaModalDialog$$ExternalSyntheticLambda0.invoke(somaModalDialogBinding);
        }
        String description = p0.getDescription();
        if (description != null) {
            int i4 = ColorUtilsCompanion + 3;
            ToggleMessage = i4 % 128;
            if (i4 % 2 == 0) {
                Style[] styleArr = new Style[2];
                styleArr[1] = Style.FlutterError;
                styleArr[1] = Style.ColorUtilsCompanion;
                spannableStringBuilderIsEnabledMessage = StyleTextExtensionKt.IsEnabledMessage(description, styleArr);
            } else {
                spannableStringBuilderIsEnabledMessage = StyleTextExtensionKt.IsEnabledMessage(description, Style.FlutterError, Style.ColorUtilsCompanion);
            }
        } else {
            spannableStringBuilderIsEnabledMessage = null;
        }
        somaModalDialog.IEngagementSignalsCallbackStub = spannableStringBuilderIsEnabledMessage;
        SomaModalDialog$$ExternalSyntheticLambda27 somaModalDialog$$ExternalSyntheticLambda27 = new SomaModalDialog$$ExternalSyntheticLambda27(somaModalDialog, spannableStringBuilderIsEnabledMessage);
        SomaModalDialogBinding somaModalDialogBinding3 = somaModalDialog.ColorUtilsCompanion;
        if (somaModalDialogBinding3 != null) {
            int i5 = ToggleMessage + 41;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            if (somaModalDialogBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding3 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda27.invoke(somaModalDialogBinding3);
        }
        String confirmButtonTitle = p0.getConfirmButtonTitle();
        somaModalDialog.ICustomTabsServiceDefault = confirmButtonTitle;
        SomaModalDialog$$ExternalSyntheticLambda23 somaModalDialog$$ExternalSyntheticLambda23 = new SomaModalDialog$$ExternalSyntheticLambda23(confirmButtonTitle);
        SomaModalDialogBinding somaModalDialogBinding4 = somaModalDialog.ColorUtilsCompanion;
        if (somaModalDialogBinding4 != null) {
            if (somaModalDialogBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding4 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda23.invoke(somaModalDialogBinding4);
        }
        Function0<Unit> function0 = new Function0() { // from class: br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesActivity$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = 2 % 2;
                int i8 = IsEnabledMessage + 101;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
                Object[] objArr = {this.IsEnabledMessageCompanion, somaModalDialog};
                Unit unit = (Unit) PreferenceCenterCategoriesActivity.IsEnabledMessage(2077656959, -2077656954, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), objArr, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
                int i10 = ColorUtilsCompanion + 61;
                IsEnabledMessage = i10 % 128;
                int i11 = i10 % 2;
                return unit;
            }
        };
        somaModalDialog.ICustomTabsServiceStub = function0;
        SomaModalDialog$$ExternalSyntheticLambda29 somaModalDialog$$ExternalSyntheticLambda29 = new SomaModalDialog$$ExternalSyntheticLambda29(function0);
        SomaModalDialogBinding somaModalDialogBinding5 = somaModalDialog.ColorUtilsCompanion;
        if (somaModalDialogBinding5 != null) {
            if (somaModalDialogBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding5 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda29.invoke(somaModalDialogBinding5);
        }
        String dismissButtonTitle = p0.getDismissButtonTitle();
        somaModalDialog.IEngagementSignalsCallbackDefault = dismissButtonTitle;
        SomaModalDialog$$ExternalSyntheticLambda38 somaModalDialog$$ExternalSyntheticLambda38 = new SomaModalDialog$$ExternalSyntheticLambda38(dismissButtonTitle);
        SomaModalDialogBinding somaModalDialogBinding6 = somaModalDialog.ColorUtilsCompanion;
        if (somaModalDialogBinding6 != null) {
            int i7 = ToggleMessage + 45;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            if (somaModalDialogBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding6 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda38.invoke(somaModalDialogBinding6);
            int i9 = ColorUtilsCompanion + 109;
            ToggleMessage = i9 % 128;
            int i10 = i9 % 2;
        }
        Function0<Unit> function02 = new Function0() { // from class: br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesActivity$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i11 = 2 % 2;
                int i12 = ColorUtilsCompanion + 111;
                IsEnabledMessage = i12 % 128;
                if (i12 % 2 != 0) {
                    Object[] objArr = {this.ColorUtils, somaModalDialog};
                    return (Unit) PreferenceCenterCategoriesActivity.IsEnabledMessage(-70720224, 70720225, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), objArr, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
                }
                Object[] objArr2 = {this.ColorUtils, somaModalDialog};
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        };
        somaModalDialog.ICustomTabsServiceStubProxy = function02;
        SomaModalDialog$$ExternalSyntheticLambda13 somaModalDialog$$ExternalSyntheticLambda13 = new SomaModalDialog$$ExternalSyntheticLambda13(function02);
        SomaModalDialogBinding somaModalDialogBinding7 = somaModalDialog.ColorUtilsCompanion;
        if (somaModalDialogBinding7 != null) {
            if (somaModalDialogBinding7 == null) {
                int i11 = ColorUtilsCompanion + 25;
                ToggleMessage = i11 % 128;
                if (i11 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i12 = ToggleMessage + 113;
                ColorUtilsCompanion = i12 % 128;
                int i13 = i12 % 2;
            } else {
                somaModalDialogBinding2 = somaModalDialogBinding7;
            }
            somaModalDialog$$ExternalSyntheticLambda13.invoke(somaModalDialogBinding2);
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "");
        Intrinsics.checkNotNullParameter(supportFragmentManager, "");
        somaModalDialog.show(supportFragmentManager, "SomaModalDialog");
    }

    private final void Messages_gKt() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 75;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        PreferenceCenterCategoriesActivityBinding preferenceCenterCategoriesActivityBinding = this.FlutterError;
        if (preferenceCenterCategoriesActivityBinding == null) {
            int i5 = i3 + 23;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            preferenceCenterCategoriesActivityBinding = null;
        }
        preferenceCenterCategoriesActivityBinding.IsEnabledMessage.setRetryClickListener(new SomaXpErrorView.RetryClickListener() { // from class: br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesActivity$setupErrorView$1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // br.com.xpinc.mobile.soma.error.SomaXpErrorView.RetryClickListener
            public final void IsEnabledMessageCompanion() {
                int i7 = 2 % 2;
                int i8 = ColorUtilsCompanion + 39;
                IsEnabledMessage = i8 % 128;
                Object obj = null;
                if (i8 % 2 != 0) {
                    this.ColorUtils.ColorUtilsCompanion().ToggleMessage();
                    obj.hashCode();
                    throw null;
                }
                this.ColorUtils.ColorUtilsCompanion().ToggleMessage();
                int i9 = ColorUtilsCompanion + 67;
                IsEnabledMessage = i9 % 128;
                if (i9 % 2 != 0) {
                    throw null;
                }
            }
        });
        int i7 = ToggleMessage + 105;
        ColorUtilsCompanion = i7 % 128;
        if (i7 % 2 != 0) {
            throw null;
        }
    }

    private final void IsEnabledMessageCompanion(boolean p0, int p1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PreferenceCenterCategoriesActivityBinding preferenceCenterCategoriesActivityBinding = this.FlutterError;
        PreferenceCenterCategoriesActivityBinding preferenceCenterCategoriesActivityBinding2 = null;
        if (preferenceCenterCategoriesActivityBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            preferenceCenterCategoriesActivityBinding = null;
        }
        preferenceCenterCategoriesActivityBinding.ColorUtilsCompanion.IsEnabledMessageCompanion.setChecked(p0);
        PreferenceCenterCategoriesActivityBinding preferenceCenterCategoriesActivityBinding3 = this.FlutterError;
        if (preferenceCenterCategoriesActivityBinding3 == null) {
            int i4 = ColorUtilsCompanion + 107;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i5 == 0) {
                preferenceCenterCategoriesActivityBinding2.hashCode();
                throw null;
            }
        } else {
            preferenceCenterCategoriesActivityBinding2 = preferenceCenterCategoriesActivityBinding3;
        }
        preferenceCenterCategoriesActivityBinding2.ColorUtilsCompanion.IsEnabledMessage.setImageDrawable(ContextCompat.getDrawable(this, p1));
    }

    private final void ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intent intentColorUtils = DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(p0));
        if (i3 == 0) {
            DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils, this);
            int i4 = 65 / 0;
        } else {
            DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils, this);
        }
        int i5 = ColorUtilsCompanion + 79;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    private final void FlutterError(String p0, SomaAlert.Mode.Type p1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaAlert.Companion companion = SomaAlert.INSTANCE;
        SomaAlert.Companion.IsEnabledMessage(this, null, p0, p1, SomaAlert.Gravity.Type.ColorUtils, 4000L, false, 2).show();
        int i4 = ColorUtilsCompanion + 5;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) throws Throwable {
        Object[] objArr2;
        char c;
        char c2;
        PreferenceCenterCategoriesActivity preferenceCenterCategoriesActivity = (PreferenceCenterCategoriesActivity) objArr[0];
        int i = 2 % 2;
        super.attachBaseContext((Context) objArr[1]);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char c3 = (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
            int iLastIndexOf = TextUtils.lastIndexOf("", '0') + 873;
            int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 35;
            byte[] bArr = $$a;
            Object[] objArr3 = new Object[1];
            a(bArr[34], bArr[18], bArr[23], objArr3);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c3, iLastIndexOf, longPressTimeout, 573025130, false, (String) objArr3[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_dropdown_menu_collapsed).substring(4, 5).length() + 21, new int[]{-1160676525, 1898851985, 1175838840, 328050240, 1714314540, -808158272, 1584899794, 566800859, -1726448626, 1588418450, 919244138, 1374157210}, objArr4);
        Class<?> cls = Class.forName((String) objArr4[0]);
        Object[] objArr5 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_input_invalid_not_allowed).substring(0, 3).length() + 12, new int[]{-99735969, -380593290, 1094301056, -1418957443, -232166262, 517217862, -1934097786, -824555396}, objArr5);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr5[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cRgb = (char) ((-16777216) - Color.rgb(0, 0, 0));
            int iIndexOf = TextUtils.indexOf((CharSequence) "", '0', 0) + 873;
            int iIndexOf2 = 35 - TextUtils.indexOf("", "");
            byte[] bArr2 = $$a;
            byte b = bArr2[29];
            byte b2 = bArr2[15];
            Object[] objArr6 = new Object[1];
            a(b, b2, b2, objArr6);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cRgb, iIndexOf, iIndexOf2, -1719256914, false, (String) objArr6[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i2 = ColorUtilsCompanion + 33;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0'));
                int iResolveSize = 872 - View.resolveSize(0, 0);
                int iAlpha = 35 - Color.alpha(0);
                byte[] bArr3 = $$a;
                Object[] objArr7 = new Object[1];
                a(bArr3[15], bArr3[11], bArr3[18], objArr7);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, iResolveSize, iAlpha, 1224434860, false, (String) objArr7[0], null);
            }
            Object[] objArr8 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i4 = ((int[]) objArr8[2])[0];
            int i5 = ((int[]) objArr8[3])[0];
            String[] strArr = (String[]) objArr8[1];
            int iMyTid = Process.myTid();
            int i6 = ((((~((~iMyTid) | (-412141605))) * TsExtractor.TS_STREAM_TYPE_HDMV_DTS) + 1606360732) + (((~(iMyTid | (-412141605))) | 575537232) * TsExtractor.TS_STREAM_TYPE_HDMV_DTS)) - 448524521;
            int i7 = (i6 << 13) ^ i6;
            int i8 = i7 ^ (i7 >>> 17);
            ((int[]) objArr2[0])[0] = i8 ^ (i8 << 5);
            c2 = 3;
            c = 2;
        } else {
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_menu_function_shortcut_label).substring(0, 9).length() + 7, new int[]{1051401139, -96966581, -1922713762, -1833913728, -1984948178, 960001739, 365548372, -512659692}, objArr9);
            Class<?> cls2 = Class.forName((String) objArr9[0]);
            Object[] objArr10 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.call_notification_answer_video_action).substring(2, 5).codePointAt(0) - 84, new int[]{-2090520924, -1659801565, 111447967, -1669503962, 635449932, -1047582431, 1460182568, 483080193}, objArr10);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr10[0], Object.class).invoke(null, preferenceCenterCategoriesActivity)).intValue();
            try {
                Object[] objArr11 = {-2032240256};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), 1236 - AndroidCharacter.getMirror('0'), Color.green(0) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr12 = {Integer.valueOf(iIntValue), 0, -448524521, ((Constructor) objColorUtils4).newInstance(objArr11), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char maxKeyCode = (char) (KeyEvent.getMaxKeyCode() >> 16);
                    int pressedStateDuration = 872 - (ViewConfiguration.getPressedStateDuration() >> 16);
                    int iIndexOf3 = 34 - TextUtils.indexOf((CharSequence) "", '0', 0);
                    byte[] bArr4 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr4[15], bArr4[11], bArr4[18], objArr13);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(maxKeyCode, pressedStateDuration, iIndexOf3, -905420359, false, (String) objArr13[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) Color.argb(0, 0, 0, 0), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 1090, TextUtils.lastIndexOf("", '0') + 53), Boolean.TYPE});
                }
                objArr2 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr12);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    int capsMode = TextUtils.getCapsMode("", 0, 0) + 872;
                    int iMyTid2 = 35 - (Process.myTid() >> 22);
                    byte[] bArr5 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(bArr5[15], bArr5[11], bArr5[18], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1), capsMode, iMyTid2, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr2);
                try {
                    Object[] objArr15 = new Object[1];
                    b(22 - (Process.myPid() >> 22), new int[]{-1160676525, 1898851985, 1175838840, 328050240, 1714314540, -808158272, 1584899794, 566800859, -1726448626, 1588418450, 919244138, 1374157210}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_headline).substring(6, 7).length() + 14, new int[]{-99735969, -380593290, 1094301056, -1418957443, -232166262, 517217862, -1934097786, -824555396}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char scrollBarFadeDuration = (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                        int iResolveOpacity = Drawable.resolveOpacity(0, 0) + 872;
                        int i9 = (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 34;
                        byte[] bArr6 = $$a;
                        byte b3 = bArr6[29];
                        byte b4 = bArr6[15];
                        Object[] objArr17 = new Object[1];
                        a(b3, b4, b4, objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarFadeDuration, iResolveOpacity, i9, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char c4 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                        int iRgb = Color.rgb(0, 0, 0) + 16778088;
                        int iBlue = 35 - Color.blue(0);
                        byte[] bArr7 = $$a;
                        Object[] objArr18 = new Object[1];
                        a(bArr7[34], bArr7[18], bArr7[23], objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(c4, iRgb, iBlue, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    int i10 = ToggleMessage + 65;
                    ColorUtilsCompanion = i10 % 128;
                    c = 2;
                    int i11 = i10 % 2;
                    c2 = 3;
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
        int i12 = ((int[]) objArr2[c2])[0];
        int i13 = ((int[]) objArr2[c])[0];
        if (i13 != i12) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr2[1];
            if (strArr2 != null) {
                for (String str : strArr2) {
                    arrayList.add(str);
                }
            }
            throw new RuntimeException(String.valueOf(i13));
        }
        Object[] objArr19 = new Object[4];
        objArr19[0] = new int[1];
        objArr19[c] = new int[]{i};
        objArr19[3] = new int[]{i};
        int i14 = ((int[]) objArr2[0])[0];
        int i15 = ((int[]) objArr2[c])[0];
        int i16 = ((int[]) objArr2[3])[0];
        objArr19[1] = (String[]) objArr2[1];
        int iMyPid = Process.myPid();
        int i17 = i14 + (((~(iMyPid | 717076376)) | 438514156) * 56) + 228463612 + (((~((~iMyPid) | 438514156)) | 717076376) * 56);
        int i18 = (i17 << 13) ^ i17;
        int i19 = i18 ^ (i18 >>> 17);
        ((int[]) objArr19[0])[0] = i19 ^ (i19 << 5);
        return null;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        PreferenceCenterCategoriesActivity preferenceCenterCategoriesActivity = (PreferenceCenterCategoriesActivity) objArr[0];
        SomaModalDialog somaModalDialog = (SomaModalDialog) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 81;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessage(preferenceCenterCategoriesActivity, somaModalDialog);
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(preferenceCenterCategoriesActivity, somaModalDialog);
        int i3 = ToggleMessage + 3;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return unitIsEnabledMessage;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        PreferenceCenterCategoriesActivity preferenceCenterCategoriesActivity = (PreferenceCenterCategoriesActivity) objArr[0];
        SomaModalDialog somaModalDialog = (SomaModalDialog) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(preferenceCenterCategoriesActivity, somaModalDialog);
        int i4 = ColorUtilsCompanion + 89;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtilsCompanion;
        }
        throw null;
    }

    static void FlutterError() {
        ColorUtils = new int[]{-1280433483, 653805772, -897938488, 1792077832, 1511897941, 1976178302, -1692379335, 931063250, 1748434877, -505206791, 59618452, 1049995415, -922332957, 1298065025, -1214415371, 1066413724, 2060568489, 1034851771};
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        int iColorUtils = ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils();
        int iColorUtils2 = ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils();
        IsEnabledMessage(-993536049, 993536052, NewCapturedTypeKt.IsEnabledMessage(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 1410161738, iColorUtils, new Object[]{this, context}, iColorUtils2);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = ToggleMessage + 25;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 != 0) {
            int i4 = 74 / 0;
        }
        int i5 = ColorUtilsCompanion + 107;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 == 0) {
            throw null;
        }
    }

    private final void ColorUtilsCompanion(PreferenceCenterCategoriesVO p0) {
        IsEnabledMessage(-1965525186, 1965525190, NewCapturedTypeKt.IsEnabledMessage(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(16) + 772028541, NewCapturedTypeKt.IsEnabledMessage(), new Object[]{this, p0}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.exo_download_paused_for_wifi).substring(0, 10).length() - 289879711);
    }

    private static final void IsEnabledMessageCompanion(PreferenceCenterCategoriesActivity preferenceCenterCategoriesActivity, boolean z) {
        Object[] objArr = {preferenceCenterCategoriesActivity, Boolean.valueOf(z)};
        IsEnabledMessage(1029077259, -1029077253, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), objArr, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
    }

    private final void IsEnabledMessageCompanion() {
        IsEnabledMessage(-1030547518, 1030547518, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_hour_suffix).substring(0, 4).length() - 177842700, NewCapturedTypeKt.IsEnabledMessage(), new Object[]{this}, NewCapturedTypeKt.IsEnabledMessage());
    }

    public static final /* synthetic */ void IsEnabledMessage(PreferenceCenterCategoriesActivity preferenceCenterCategoriesActivity, PreferenceCenterCategoriesVO preferenceCenterCategoriesVO) {
        int iColorUtils = ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils();
        int iColorUtils2 = ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils();
        IsEnabledMessage(-49789009, 49789011, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), iColorUtils, new Object[]{preferenceCenterCategoriesActivity, preferenceCenterCategoriesVO}, iColorUtils2);
    }

    public static /* synthetic */ Unit ColorUtils(PreferenceCenterCategoriesActivity preferenceCenterCategoriesActivity, CategoriesActions categoriesActions) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 55;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(preferenceCenterCategoriesActivity, categoriesActions);
        int i4 = ToggleMessage + 53;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit ColorUtils(PreferenceCenterCategoriesActivity preferenceCenterCategoriesActivity, CheckBoxDataVO checkBoxDataVO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(preferenceCenterCategoriesActivity, checkBoxDataVO);
        int i4 = ToggleMessage + 115;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ void IsEnabledMessage(DialogInterface dialogInterface) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(dialogInterface);
        if (i3 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit ColorUtils(PreferenceCenterCategoriesActivity preferenceCenterCategoriesActivity, SomaModalDialog somaModalDialog) {
        Object[] objArr = {preferenceCenterCategoriesActivity, somaModalDialog};
        return (Unit) IsEnabledMessage(-70720224, 70720225, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), objArr, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(PreferenceCenterCategoriesActivity preferenceCenterCategoriesActivity, Integer num) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(preferenceCenterCategoriesActivity, num);
        int i4 = ColorUtilsCompanion + 41;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ void FlutterError(PreferenceCenterCategoriesActivity preferenceCenterCategoriesActivity, boolean z) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Object[] objArr = {preferenceCenterCategoriesActivity, Boolean.valueOf(z)};
            IsEnabledMessage(1029077259, -1029077253, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), objArr, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
            return;
        }
        Object[] objArr2 = {preferenceCenterCategoriesActivity, Boolean.valueOf(z)};
        IsEnabledMessage(1029077259, -1029077253, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), objArr2, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
        throw null;
    }

    public static /* synthetic */ void FlutterError(PreferenceCenterCategoriesActivity preferenceCenterCategoriesActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(preferenceCenterCategoriesActivity);
        int i4 = ColorUtilsCompanion + 35;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(PreferenceCenterCategoriesActivity preferenceCenterCategoriesActivity, SomaModalDialog somaModalDialog) {
        Object[] objArr = {preferenceCenterCategoriesActivity, somaModalDialog};
        return (Unit) IsEnabledMessage(2077656959, -2077656954, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), objArr, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
    }
}
