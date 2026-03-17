package br.com.xp.push.pendingItem.presentation.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentManager.PopBackStackState;
import br.com.xp.base.BaseActivity;
import br.com.xp.components.keyboard.model.Key;
import br.com.xp.push.R;
import br.com.xp.push.pendingItem.domain.PendingItemsViewContract;
import br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewFragment;
import br.com.xp.push.pendingItem.fragments.html.presentation.HtmlViewFragment;
import br.com.xp.push.pendingItem.fragments.order.presentation.OrderViewFragment;
import br.com.xp.push.pendingItem.fragments.pdf.presentation.normal.PdfViewFragment;
import br.com.xp.push.pendingItem.fragments.rolloutOrder.presentation.RolloutOrderViewFragment;
import br.com.xp.push.summary.domain.model.PendingItem;
import br.com.xp.signature.screen.presentation.ElectronicSignatureActivity;
import br.com.xpinc.stock.trading.trade.domain.model.StockTrade;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.snackbar.Snackbar;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.signers.Ed25519ctxSigner;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 62\u00020\u00012\u00020\u00022\u00020\u0003:\u00016B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00102\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u0005J\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u0012J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u0012J\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001b\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0012J\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u0012J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00100\u001dH\u0016¢\u0006\u0004\b\u001b\u0010\u001eJ\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0005J\u001f\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020 H\u0002¢\u0006\u0004\b\u001b\u0010!J\u000f\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u0005J)\u0010%\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\"2\u0006\u0010\u0015\u001a\u00020\"2\b\u0010$\u001a\u0004\u0018\u00010#H\u0014¢\u0006\u0004\b%\u0010&J'\u0010\u0019\u001a\u00020\b2\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0013j\b\u0012\u0004\u0012\u00020\u0014`'H\u0016¢\u0006\u0004\b\u0019\u0010(J\u001d\u0010\u001a\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016¢\u0006\u0004\b\u001a\u0010(J\u0017\u0010)\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0010H\u0016¢\u0006\u0004\b)\u0010\u0012J\u000f\u0010)\u001a\u00020\bH\u0016¢\u0006\u0004\b)\u0010\u0005J\u0019\u0010\u0019\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\u0019\u0010*J\u0017\u0010+\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0010H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\bH\u0014¢\u0006\u0004\b-\u0010\u0005R*\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0013j\n\u0012\u0004\u0012\u00020\u0010\u0018\u0001`'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010.R\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010.R\"\u00100\u001a\u00020/8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105"}, d2 = {"Lbr/com/xp/push/pendingItem/presentation/view/PendingItemsViewActivity;", "Lbr/com/xp/push/pendingItem/domain/PendingItemsViewContract$IView;", "Lbr/com/xp/base/BaseActivity;", "Lbr/com/xp/push/pendingItem/presentation/view/PendingItemListener;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "ToggleMessage", "(Lbr/com/xp/push/summary/domain/model/PendingItem;)V", "Ljava/util/ArrayList;", "Lbr/com/xp/components/keyboard/model/Key;", "p1", "ColorUtils", "(Lbr/com/xp/push/summary/domain/model/PendingItem;Ljava/util/ArrayList;)V", "onBackPressed", "IsEnabledMessage", "ColorUtilsCompanion", "FlutterError", "WakelockPlusApiCompanion", "", "()Ljava/util/List;", "Landroidx/fragment/app/Fragment;", "", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;)V", "", "Landroid/content/Intent;", "p2", "onActivityResult", "(IILandroid/content/Intent;)V", "Lkotlin/collections/ColorUtilsCompanion;", "(Ljava/util/ArrayList;)V", "IsEnabledMessageCompanion", "(Ljava/lang/String;)V", "ToggleMessageCompanion", "(Lbr/com/xp/push/summary/domain/model/PendingItem;)Z", "onDestroy", "Ljava/util/ArrayList;", "Lbr/com/xp/push/pendingItem/domain/PendingItemsViewContract$IPresenter;", "presenter", "Lbr/com/xp/push/pendingItem/domain/PendingItemsViewContract$IPresenter;", "getPresenter", "()Lbr/com/xp/push/pendingItem/domain/PendingItemsViewContract$IPresenter;", "setPresenter", "(Lbr/com/xp/push/pendingItem/domain/PendingItemsViewContract$IPresenter;)V", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PendingItemsViewActivity extends BaseActivity implements PendingItemsViewContract.IView, PendingItemListener {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private ArrayList<PendingItem> FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private ArrayList<PendingItem> ColorUtils = new ArrayList<>();

    @Inject
    public PendingItemsViewContract.IPresenter presenter;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i4;
        int i8 = ~(i7 | i5);
        int i9 = (~(i7 | i)) | i8;
        int i10 = ~i5;
        int i11 = ~(i10 | i4);
        int i12 = i8 | i11 | (~(i10 | i));
        int i13 = (~((~i) | i10)) | i8 | i11;
        int i14 = i4 + i5 + i2 + ((-369695973) * i3) + (1794320298 * i6);
        int i15 = i14 * i14;
        int i16 = ((-1820121865) * i4) + 1478230016 + (776760710 * i5) + ((-1698084721) * i9) + ((-1731255050) * i12) + (865627525 * i13) + ((-88866816) * i2) + (217841664 * i3) + ((-410517504) * i6) + ((-175177728) * i15);
        int i17 = ((i4 * 1872133577) - 2052485254) + (i5 * 1872135674) + (i9 * 2097) + (i12 * (-1398)) + (i13 * 699) + (i2 * 1872134975) + (i3 * (-1328892763)) + (i6 * (-1296121642)) + (i15 * (-1691287552));
        int i18 = i16 + (i17 * i17 * (-1729036288));
        return i18 != 1 ? i18 != 2 ? i18 != 3 ? IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr) : ColorUtils(objArr) : IsEnabledMessageCompanion(objArr);
    }

    /* JADX INFO: renamed from: br.com.xp.push.pendingItem.presentation.view.PendingItemsViewActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xp/push/pendingItem/presentation/view/PendingItemsViewActivity$Companion_;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Ljava/util/ArrayList;", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "Lkotlin/collections/ColorUtilsCompanion;", "p1", "Landroid/content/Intent;", "ColorUtilsCompanion", "(Landroid/content/Context;Ljava/util/ArrayList;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        private Companion() {
        }

        public static Intent ColorUtilsCompanion(Context p0, ArrayList<PendingItem> p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intent intentPutParcelableArrayListExtra = new Intent(p0, (Class<?>) PendingItemsViewActivity.class).putParcelableArrayListExtra("pendingItemList2", p1);
            Intrinsics.checkNotNullExpressionValue(intentPutParcelableArrayListExtra, "");
            int i2 = FlutterError + 57;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return intentPutParcelableArrayListExtra;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final PendingItemsViewContract.IPresenter getPresenter() {
        int i = 2 % 2;
        PendingItemsViewContract.IPresenter iPresenter = this.presenter;
        if (iPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i2 = IsEnabledMessage;
        int i3 = i2 + 67;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 67;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 4 / 0;
        }
        return iPresenter;
    }

    private static final void FlutterError(PendingItemsViewActivity pendingItemsViewActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(pendingItemsViewActivity, "");
            pendingItemsViewActivity.ColorUtils();
        } else {
            Intrinsics.checkNotNullParameter(pendingItemsViewActivity, "");
            pendingItemsViewActivity.ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtilsCompanion(java.lang.Object[] r8) {
        /*
            r0 = 0
            r1 = r8[r0]
            br.com.xp.push.pendingItem.presentation.view.PendingItemsViewActivity r1 = (br.com.xp.push.pendingItem.presentation.view.PendingItemsViewActivity) r1
            r2 = 1
            r8 = r8[r2]
            android.os.Bundle r8 = (android.os.Bundle) r8
            r3 = 2
            int r4 = r3 % r3
            super.onCreate(r8)
            int r8 = br.com.xp.push.R.layout.WakelockPlusApiCompanion
            r1.setContentView(r8)
            int r8 = br.com.xp.push.R.id.RemoteActionCompatParcelizer
            android.view.View r8 = r1.findViewById(r8)
            java.lang.String r4 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8, r4)
            androidx.appcompat.widget.Toolbar r8 = (androidx.appcompat.widget.Toolbar) r8
            r1.setSupportActionBar(r8)
            br.com.xp.push.pendingItem.domain.PendingItemsViewContract$IPresenter r8 = r1.getPresenter()
            r8.ColorUtilsCompanion()
            android.content.Intent r8 = r1.getIntent()
            r5 = 0
            if (r8 == 0) goto L4f
            int r6 = br.com.xp.push.pendingItem.presentation.view.PendingItemsViewActivity.IsEnabledMessageCompanion
            int r6 = r6 + 3
            int r7 = r6 % 128
            br.com.xp.push.pendingItem.presentation.view.PendingItemsViewActivity.IsEnabledMessage = r7
            int r6 = r6 % r3
            if (r6 == 0) goto L4b
            android.os.Bundle r8 = r8.getExtras()
            if (r8 == 0) goto L4f
            java.lang.String r6 = "pendingItemList2"
            java.util.ArrayList r8 = r8.getParcelableArrayList(r6)
            goto L50
        L4b:
            r8.getExtras()
            throw r5
        L4f:
            r8 = r5
        L50:
            r1.FlutterError = r8
            int r8 = br.com.xp.push.R.id.Messages_gKt
            android.view.View r8 = r1.findViewById(r8)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r4)
            android.widget.Button r8 = (android.widget.Button) r8
            java.util.ArrayList<br.com.xp.push.summary.domain.model.PendingItem> r4 = r1.FlutterError
            if (r4 == 0) goto La5
            int r6 = br.com.xp.push.pendingItem.presentation.view.PendingItemsViewActivity.IsEnabledMessage
            int r6 = r6 + 89
            int r7 = r6 % 128
            br.com.xp.push.pendingItem.presentation.view.PendingItemsViewActivity.IsEnabledMessageCompanion = r7
            int r6 = r6 % r3
            if (r6 != 0) goto L97
            br.com.xp.push.pendingItem.domain.PendingItemsViewContract$IPresenter r6 = r1.getPresenter()
            r6.FlutterError(r4)
            android.content.ComponentName r6 = r1.getCallingActivity()
            if (r6 == 0) goto L93
            int r6 = br.com.xp.push.pendingItem.presentation.view.PendingItemsViewActivity.IsEnabledMessage
            int r6 = r6 + 53
            int r7 = r6 % 128
            br.com.xp.push.pendingItem.presentation.view.PendingItemsViewActivity.IsEnabledMessageCompanion = r7
            int r6 = r6 % r3
            if (r6 == 0) goto L8b
            int r4 = r4.size()
            if (r4 > r2) goto L93
            goto L91
        L8b:
            int r4 = r4.size()
            if (r4 > r2) goto L93
        L91:
            r0 = 8
        L93:
            r8.setVisibility(r0)
            goto La5
        L97:
            br.com.xp.push.pendingItem.domain.PendingItemsViewContract$IPresenter r8 = r1.getPresenter()
            r8.FlutterError(r4)
            r1.getCallingActivity()
            r5.hashCode()
            throw r5
        La5:
            br.com.xp.push.pendingItem.presentation.view.PendingItemsViewActivity$$ExternalSyntheticLambda0 r0 = new br.com.xp.push.pendingItem.presentation.view.PendingItemsViewActivity$$ExternalSyntheticLambda0
            r0.<init>()
            r8.setOnClickListener(r0)
            br.com.xp.push.pendingItem.domain.PendingItemsViewContract$IPresenter r8 = r1.getPresenter()
            r8.IsEnabledMessageCompanion()
            int r8 = br.com.xp.push.pendingItem.presentation.view.PendingItemsViewActivity.IsEnabledMessageCompanion
            int r8 = r8 + r2
            int r0 = r8 % 128
            br.com.xp.push.pendingItem.presentation.view.PendingItemsViewActivity.IsEnabledMessage = r0
            int r8 = r8 % r3
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.pendingItem.presentation.view.PendingItemsViewActivity.ColorUtilsCompanion(java.lang.Object[]):java.lang.Object");
    }

    @Override // br.com.xp.base.BaseActivity, android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        int i = 2 % 2;
        Callback.onOptionsItemSelected_enter(item);
        try {
            Intrinsics.checkNotNullParameter(item, "");
            if (item.getItemId() == 16908332) {
                int i2 = IsEnabledMessageCompanion + 69;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    onBackPressed();
                    throw null;
                }
                onBackPressed();
            }
            Callback.onOptionsItemSelected_exit();
            int i3 = IsEnabledMessage + 87;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 37 / 0;
            }
            return true;
        } catch (Throwable th) {
            Callback.onOptionsItemSelected_exit();
            throw th;
        }
    }

    @Override // br.com.xp.push.pendingItem.presentation.view.PendingItemListener
    public final void ToggleMessage(PendingItem p0) {
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            getPresenter();
            getCallingActivity();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        PendingItemsViewContract.IPresenter presenter = getPresenter();
        if (getCallingActivity() != null) {
            int i3 = IsEnabledMessage + 15;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            z = true;
        } else {
            z = false;
        }
        presenter.FlutterError(p0, z);
    }

    @Override // br.com.xp.push.pendingItem.presentation.view.PendingItemListener
    public final void ColorUtils(PendingItem p0, ArrayList<Key> p1) {
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            getPresenter();
            getCallingActivity();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        PendingItemsViewContract.IPresenter presenter = getPresenter();
        if (getCallingActivity() != null) {
            int i3 = IsEnabledMessage + 93;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            z = true;
        } else {
            z = false;
        }
        presenter.FlutterError(p0, z, p1);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 103;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.IsEnabledMessage.size();
            BackStackRecord backStackRecord = supportFragmentManager.IEngagementSignalsCallback;
            obj.hashCode();
            throw null;
        }
        FragmentManager supportFragmentManager2 = getSupportFragmentManager();
        int size = supportFragmentManager2.IsEnabledMessage.size();
        if (supportFragmentManager2.IEngagementSignalsCallback != null) {
            int i4 = IsEnabledMessage + 113;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            i = 1;
        } else {
            i = 0;
        }
        if (size + i <= 1) {
            setResult(0, new Intent());
            finish();
            return;
        }
        FragmentManager supportFragmentManager3 = getSupportFragmentManager();
        supportFragmentManager3.IsEnabledMessageCompanion((FragmentManager.OpGenerator) supportFragmentManager3.new PopBackStackState(null, -1, 0), false);
        int i6 = IsEnabledMessage + 11;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    @Override // br.com.xp.push.pendingItem.domain.PendingItemsViewContract.IView
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 23;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ArrayList<PendingItem> arrayList = this.FlutterError;
        if (arrayList != null) {
            int i5 = i2 + 89;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            getPresenter().FlutterError(arrayList);
            if (i6 == 0) {
                int i7 = 81 / 0;
            }
        }
    }

    @Override // br.com.xp.push.pendingItem.domain.PendingItemsViewContract.IView
    public final void ColorUtilsCompanion(PendingItem p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            PdfViewFragment.Companion companion = PdfViewFragment.INSTANCE;
            FlutterError(PdfViewFragment.Companion.IsEnabledMessage(p0), "PdfViewFragment");
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            PdfViewFragment.Companion companion2 = PdfViewFragment.INSTANCE;
            FlutterError(PdfViewFragment.Companion.IsEnabledMessage(p0), "PdfViewFragment");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // br.com.xp.push.pendingItem.domain.PendingItemsViewContract.IView
    public final void IsEnabledMessage(PendingItem p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            HtmlViewFragment.Companion companion = HtmlViewFragment.INSTANCE;
            FlutterError(HtmlViewFragment.Companion.ColorUtilsCompanion(p0), "HtmlViewFragment");
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            HtmlViewFragment.Companion companion2 = HtmlViewFragment.INSTANCE;
            FlutterError(HtmlViewFragment.Companion.ColorUtilsCompanion(p0), "HtmlViewFragment");
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        PendingItemsViewActivity pendingItemsViewActivity = (PendingItemsViewActivity) objArr[0];
        PendingItem pendingItem = (PendingItem) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(pendingItem, "");
            OrderViewFragment.Companion companion = OrderViewFragment.INSTANCE;
            pendingItemsViewActivity.FlutterError(OrderViewFragment.Companion.IsEnabledMessageCompanion(pendingItem), "OrderViewFragment");
            return null;
        }
        Intrinsics.checkNotNullParameter(pendingItem, "");
        OrderViewFragment.Companion companion2 = OrderViewFragment.INSTANCE;
        pendingItemsViewActivity.FlutterError(OrderViewFragment.Companion.IsEnabledMessageCompanion(pendingItem), "OrderViewFragment");
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.push.pendingItem.domain.PendingItemsViewContract.IView
    public final void ColorUtils(PendingItem p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        EditOrderViewFragment.Companion companion = EditOrderViewFragment.INSTANCE;
        FlutterError(EditOrderViewFragment.Companion.IsEnabledMessage(p0), "EditOrderViewFragment");
        int i4 = IsEnabledMessage + 97;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xp.push.pendingItem.domain.PendingItemsViewContract.IView
    public final void WakelockPlusApiCompanion(PendingItem p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        RolloutOrderViewFragment.Companion companion = RolloutOrderViewFragment.INSTANCE;
        FlutterError(RolloutOrderViewFragment.Companion.ColorUtilsCompanion(p0), "RolloutOrderViewFragment");
        int i4 = IsEnabledMessageCompanion + 125;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 44 / 0;
        }
    }

    @Override // br.com.xp.push.pendingItem.domain.PendingItemsViewContract.IView
    public final List<PendingItem> FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtils;
        }
        int i3 = 26 / 0;
        return this.ColorUtils;
    }

    @Override // br.com.xp.push.pendingItem.domain.PendingItemsViewContract.IView
    public final void ColorUtils() {
        int i = 2 % 2;
        Intent intent = new Intent();
        intent.putParcelableArrayListExtra("pendingItemResponse", this.ColorUtils);
        setResult(-1, intent);
        finish();
        int i2 = IsEnabledMessageCompanion + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void FlutterError(Fragment p0, String p1) {
        int i = 2 % 2;
        BackStackRecord backStackRecord = new BackStackRecord(getSupportFragmentManager());
        int i2 = R.anim.ColorUtilsCompanion;
        int i3 = R.anim.ColorUtils;
        int i4 = R.anim.ColorUtils;
        int i5 = R.anim.ColorUtils;
        backStackRecord.WakelockPlusApiCompanionExternalSyntheticLambda1 = i2;
        backStackRecord.WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        backStackRecord.ICustomTabsCallback = i4;
        backStackRecord._BOUNDARY = i5;
        if (!backStackRecord.ToggleMessage) {
            throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
        }
        int i6 = IsEnabledMessage + 117;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        backStackRecord.ColorUtils = true;
        backStackRecord.ArtificialStackFrames = null;
        int i8 = IsEnabledMessage + 57;
        int i9 = i8 % 128;
        IsEnabledMessageCompanion = i9;
        int i10 = i8 % 2;
        int i11 = i9 + 21;
        IsEnabledMessage = i11 % 128;
        int i12 = i11 % 2;
        Intrinsics.checkNotNullExpressionValue(backStackRecord, "");
        backStackRecord.ColorUtils(R.id.WakelockPlusApiCompanionExternalSyntheticLambda1, p0, p1, 1);
        backStackRecord.FlutterError();
        int i13 = IsEnabledMessageCompanion + 95;
        IsEnabledMessage = i13 % 128;
        int i14 = i13 % 2;
    }

    @Override // br.com.xp.push.pendingItem.domain.PendingItemsViewContract.IView
    public final void ColorUtilsCompanion() {
        Intent intentNewInstance$default;
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 121;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            intentNewInstance$default = ElectronicSignatureActivity.Companion.newInstance$default(ElectronicSignatureActivity.INSTANCE, this, null, 5, null);
            i = 251;
        } else {
            intentNewInstance$default = ElectronicSignatureActivity.Companion.newInstance$default(ElectronicSignatureActivity.INSTANCE, this, null, 2, null);
            i = 1234;
        }
        startActivityForResult(intentNewInstance$default, i);
        overridePendingTransition(R.anim.IsEnabledMessage, R.anim.FlutterError);
        int i4 = IsEnabledMessage + 103;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        PendingItemsViewActivity pendingItemsViewActivity = (PendingItemsViewActivity) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int iIntValue2 = ((Number) objArr[2]).intValue();
        Intent intent = (Intent) objArr[3];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onActivityResult(iIntValue, iIntValue2, intent);
        pendingItemsViewActivity.getPresenter().IsEnabledMessageCompanion(iIntValue, iIntValue2, intent);
        int i4 = IsEnabledMessage + 77;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    @Override // br.com.xp.push.pendingItem.domain.PendingItemsViewContract.IView
    public final void IsEnabledMessage(ArrayList<Key> p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        getPresenter().ColorUtils(p0, this.ColorUtils);
        int i4 = IsEnabledMessage + 51;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.push.pendingItem.domain.PendingItemsViewContract.IView
    public final void ColorUtilsCompanion(ArrayList<Key> p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            getPresenter().ColorUtils(p0, this.ColorUtils);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        getPresenter().ColorUtils(p0, this.ColorUtils);
        int i3 = IsEnabledMessage + 91;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // br.com.xp.push.pendingItem.domain.PendingItemsViewContract.IView
    public final void IsEnabledMessageCompanion(PendingItem p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (ToggleMessageCompanion(p0)) {
            int i2 = IsEnabledMessage + 119;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                this.ColorUtils.add(p0);
                throw null;
            }
            this.ColorUtils.add(p0);
        }
        int i3 = IsEnabledMessageCompanion + 87;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // br.com.xp.push.pendingItem.domain.PendingItemsViewContract.IView
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        IsEnabledMessageCompanion = i2 % 128;
        (i2 % 2 != 0 ? Toast.makeText(this, "Ação concluída com sucesso. Acesse a sua área de perfil para visualizar suas aprovações", 0) : Toast.makeText(this, "Ação concluída com sucesso. Acesse a sua área de perfil para visualizar suas aprovações", 0)).show();
        finish();
        int i3 = IsEnabledMessageCompanion + 101;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        PendingItemsViewActivity pendingItemsViewActivity = (PendingItemsViewActivity) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            View viewFindViewById = pendingItemsViewActivity.findViewById(R.id.WakelockPlusApiCompanionExternalSyntheticLambda1);
            if (str == null) {
                str = "";
                int i3 = IsEnabledMessage + 11;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
            }
            Snackbar.make(viewFindViewById, str, 0).show();
            return null;
        }
        pendingItemsViewActivity.findViewById(R.id.WakelockPlusApiCompanionExternalSyntheticLambda1);
        obj.hashCode();
        throw null;
    }

    private final boolean ToggleMessageCompanion(PendingItem p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        IsEnabledMessageCompanion = i2 % 128;
        return !(i2 % 2 != 0 ? this.ColorUtils : this.ColorUtils).contains(p0);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            getPresenter().ColorUtils();
            super.onDestroy();
            int i3 = 1 / 0;
        } else {
            getPresenter().ColorUtils();
            super.onDestroy();
        }
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
    }

    public final void setPresenter(PendingItemsViewContract.IPresenter iPresenter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iPresenter, "");
        this.presenter = iPresenter;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.push.pendingItem.domain.PendingItemsViewContract.IView
    public final void IsEnabledMessage(String p0) {
        IsEnabledMessageCompanion(StockTrade.ColorUtils(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 1600193245, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(13) - 1475148088, 879227235, -879227235, new Object[]{this, p0}, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        IsEnabledMessageCompanion(StockTrade.ColorUtils(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_range_picker_scroll_to_previous_month).substring(6, 8).length() + 1806717546, StockTrade.ColorUtils(), -1627487912, 1627487915, new Object[]{this, p0}, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public final void onActivityResult(int p0, int p1, Intent p2) {
        IsEnabledMessageCompanion(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), StockTrade.ColorUtils(), StockTrade.ColorUtils(), 643261024, -643261022, new Object[]{this, Integer.valueOf(p0), Integer.valueOf(p1), p2}, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
    }

    @Override // br.com.xp.push.pendingItem.domain.PendingItemsViewContract.IView
    public final void FlutterError(PendingItem p0) {
        IsEnabledMessageCompanion(StockTrade.ColorUtils(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_action_bar_home_description).substring(0, 3).codePointAt(1) + 646614543, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), -760865832, 760865833, new Object[]{this, p0}, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
    }

    private static /* synthetic */ void ColorUtilsCompanion(PendingItemsViewActivity pendingItemsViewActivity, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(pendingItemsViewActivity);
            Callback.onClick_exit();
            int i4 = IsEnabledMessage + 9;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        int i = WakelockPlusApi + 75;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$d7DQazfr1MGuCZxFf-agssa3r64, reason: not valid java name */
    public static /* synthetic */ void m374$r8$lambda$d7DQazfr1MGuCZxFfagssa3r64(PendingItemsViewActivity pendingItemsViewActivity, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(pendingItemsViewActivity, view);
        if (i3 != 0) {
            throw null;
        }
    }
}
