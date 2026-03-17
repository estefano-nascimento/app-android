package br.com.xp.base;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import br.com.xp.components.XPProgressDialog;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xpinc.mobile.commons.adobe.IAdobe;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.callback.Callback;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import dagger.android.support.DaggerAppCompatActivity;
import io.reactivex.disposables.CompositeDisposable;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "Use MVVM architecture")
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000 P2\u00020\u00012\u00020\u0002:\u0001PB\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0010\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0010\u0010\u0016J\u001f\u0010\u0010\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0010\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u001b\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0012¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\u001f\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b\u001f\u0010#J\u0015\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u0012¢\u0006\u0004\b%\u0010 J\u0015\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u0014¢\u0006\u0004\b%\u0010\u001dJ\u0017\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0007H\u0016¢\u0006\u0004\b+\u0010\u0004J\u000f\u0010,\u001a\u00020\u0007H\u0016¢\u0006\u0004\b,\u0010\u0004J\u000f\u0010-\u001a\u00020\u0007H\u0016¢\u0006\u0004\b-\u0010\u0004J\u000f\u0010.\u001a\u00020\u0007H\u0016¢\u0006\u0004\b.\u0010\u0004J\u000f\u0010/\u001a\u00020\u0007H\u0016¢\u0006\u0004\b/\u0010\u0004J\u000f\u00100\u001a\u00020\u0007H\u0016¢\u0006\u0004\b0\u0010\u0004J\u000f\u00101\u001a\u00020\u0007H\u0016¢\u0006\u0004\b1\u0010\u0004J\u0017\u00103\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u0014H\u0016¢\u0006\u0004\b3\u0010\u001dJ\u000f\u00104\u001a\u00020\u0007H\u0016¢\u0006\u0004\b4\u0010\u0004J\u000f\u00105\u001a\u00020\u0007H\u0016¢\u0006\u0004\b5\u0010\u0004J!\u00106\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0007H\u0016¢\u0006\u0004\b8\u0010\u0004J\r\u00109\u001a\u00020\u0007¢\u0006\u0004\b9\u0010\u0004J\u0017\u0010:\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b:\u0010\rR\"\u0010<\u001a\u00020;8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR$\u0010C\u001a\u0004\u0018\u00010B8\u0005@\u0005X\u0085\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u0016\u0010I\u001a\u00020\u00148\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u001a\u0010L\u001a\u00020K8\u0005X\u0085\u0004¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O"}, d2 = {"Lbr/com/xp/base/BaseActivity;", "Lbr/com/xp/base/BaseMvpView;", "Ldagger/android/support/DaggerAppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "Landroidx/appcompat/widget/Toolbar;", "toolbar", "setSupportActionBar", "(Landroidx/appcompat/widget/Toolbar;)V", "", "type", "", "title", "(Landroidx/appcompat/widget/Toolbar;ILjava/lang/String;)V", "(Landroidx/appcompat/widget/Toolbar;Ljava/lang/String;)V", "setToolbarType", "(ILandroidx/appcompat/widget/Toolbar;)V", "resId", "paintIconAccordingTheme", "setToolbarTitle", "(Ljava/lang/String;)V", "icon", "setToolbarIcon", "(I)V", "Landroid/graphics/drawable/Drawable;", "drawable", "(Landroid/graphics/drawable/Drawable;)V", TtmlNode.ATTR_TTS_COLOR, "setToolbarColor", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "hideToolbarTitle", "showToolbarTitle", "showLoading", "hideLoadingNow", "hideLoading", "showDefaultErrorView", "hideDefaultErrorView", "text", "setDefaultErrorViewText", "showEmptyView", "hideEmptyView", "setupDefaultErrorView", "(Ljava/lang/String;Ljava/lang/Integer;)V", "onTryAgainClicked", "setColorStatusBar", "handleIntent", "Lbr/com/xpinc/mobile/commons/adobe/IAdobe;", MessagingConstants.ContentCard.UIKeys.ADOBE, "Lbr/com/xpinc/mobile/commons/adobe/IAdobe;", "getAdobe", "()Lbr/com/xpinc/mobile/commons/adobe/IAdobe;", "setAdobe", "(Lbr/com/xpinc/mobile/commons/adobe/IAdobe;)V", "Lbr/com/xp/components/XPProgressDialog;", "xpProgressDialog", "Lbr/com/xp/components/XPProgressDialog;", "getXpProgressDialog", "()Lbr/com/xp/components/XPProgressDialog;", "setXpProgressDialog", "(Lbr/com/xp/components/XPProgressDialog;)V", "toolbarTitle", "Ljava/lang/String;", "Lio/reactivex/disposables/CompositeDisposable;", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "getCompositeDisposable", "()Lio/reactivex/disposables/CompositeDisposable;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class BaseActivity extends DaggerAppCompatActivity implements BaseMvpView {
    public static final int CONTENT_VIEW = 0;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int EMPTY_VIEW = 2;
    public static final int ERROR_VIEW = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 1;
    public static final int TYPE_BACK = 0;
    public static final int TYPE_CLOSE = 1;

    @Inject
    public IAdobe adobe;
    private XPProgressDialog xpProgressDialog;
    private String toolbarTitle = "";
    private final CompositeDisposable compositeDisposable = new CompositeDisposable();

    @Inject
    public BaseActivity() {
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0087T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0087T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0087T¢\u0006\u0006\n\u0004\b\n\u0010\u0006"}, d2 = {"Lbr/com/xp/base/BaseActivity$Companion;", "", "<init>", "()V", "", "TYPE_BACK", "I", "TYPE_CLOSE", "CONTENT_VIEW", "ERROR_VIEW", "EMPTY_VIEW"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final IAdobe getAdobe() {
        int i = 2 % 2;
        IAdobe iAdobe = this.adobe;
        if (iAdobe != null) {
            int i2 = FlutterError + 13;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return iAdobe;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = ColorUtilsCompanion + 85;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        int i = 2 % 2;
        super.onCreate(savedInstanceState);
        this.xpProgressDialog = new XPProgressDialog();
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "");
        handleIntent(intent);
        int i2 = ColorUtilsCompanion + 47;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(intent, "");
            super.onNewIntent(intent);
            handleIntent(intent);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(intent, "");
        super.onNewIntent(intent);
        handleIntent(intent);
        int i3 = FlutterError + 105;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public void setSupportActionBar(Toolbar toolbar) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        setSupportActionBar(toolbar, "");
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtilsCompanion + 25;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void setSupportActionBar$default(BaseActivity baseActivity, Toolbar toolbar, int i, String str, int i2, Object obj) {
        int i3 = 2 % 2;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSupportActionBar");
        }
        int i4 = ColorUtilsCompanion + 49;
        int i5 = i4 % 128;
        FlutterError = i5;
        if (i4 % 2 != 0 ? (i2 & 2) != 0 : (i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            int i6 = i5 + 17;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str = "";
        }
        baseActivity.setSupportActionBar(toolbar, i, str);
    }

    public final void setSupportActionBar(Toolbar toolbar, int type, String title) {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        super.setSupportActionBar(toolbar);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.ColorUtilsCompanion(true);
        }
        ActionBar supportActionBar2 = getSupportActionBar();
        if (supportActionBar2 != null) {
            int i4 = FlutterError + 105;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                supportActionBar2.WakelockPlusApi();
                throw null;
            }
            supportActionBar2.WakelockPlusApi();
        }
        setToolbarType(type, toolbar);
        setToolbarTitle(title);
        int i5 = ColorUtilsCompanion + 37;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setSupportActionBar(Toolbar toolbar, String title) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        super.setSupportActionBar(toolbar);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            int i4 = FlutterError + 23;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                supportActionBar.ColorUtilsCompanion(false);
            } else {
                supportActionBar.ColorUtilsCompanion(true);
            }
            int i5 = FlutterError + 81;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        ActionBar supportActionBar2 = getSupportActionBar();
        if (supportActionBar2 != null) {
            supportActionBar2.WakelockPlusApi();
        }
        setToolbarTitle(title);
        int i7 = ColorUtilsCompanion + 55;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
    }

    public final void setToolbarType(int type, Toolbar toolbar) {
        int i = 2 % 2;
        if (type == 0) {
            paintIconAccordingTheme(R.drawable.IsEnabledMessage, toolbar);
            return;
        }
        int i2 = ColorUtilsCompanion + 115;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            if (type != 0) {
                return;
            }
        } else if (type != 1) {
            return;
        }
        paintIconAccordingTheme(R.drawable.ColorUtils, toolbar);
        int i3 = ColorUtilsCompanion + 47;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
    }

    private final void paintIconAccordingTheme(int resId, Toolbar toolbar) {
        int i = 2 % 2;
        if (toolbar != null) {
            int i2 = FlutterError + 109;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Drawable drawableIsEnabledMessageCompanion = ContextExtensionKt.IsEnabledMessageCompanion(this, resId);
                if (drawableIsEnabledMessageCompanion != null) {
                    Context context = toolbar.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "");
                    drawableIsEnabledMessageCompanion.setColorFilter(com.xpinc.soma.utils.ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.FlutterError), PorterDuff.Mode.SRC_ATOP);
                    setToolbarIcon(drawableIsEnabledMessageCompanion);
                    int i3 = FlutterError + 77;
                    ColorUtilsCompanion = i3 % 128;
                    if (i3 % 2 != 0) {
                        throw null;
                    }
                    return;
                }
                setToolbarIcon(resId);
                return;
            }
            ContextExtensionKt.IsEnabledMessageCompanion(this, resId);
            throw null;
        }
    }

    public final void setToolbarTitle(String title) {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(title, "");
            this.toolbarTitle = title;
            getSupportActionBar();
            throw null;
        }
        Intrinsics.checkNotNullParameter(title, "");
        this.toolbarTitle = title;
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.IsEnabledMessage(this.toolbarTitle);
        }
        int i3 = ColorUtilsCompanion + 109;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setToolbarIcon(int icon) {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            getSupportActionBar();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            int i3 = ColorUtilsCompanion + 113;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            supportActionBar.ColorUtils(ContextExtensionKt.IsEnabledMessageCompanion(this, icon));
            if (i4 == 0) {
                int i5 = 37 / 0;
            }
        }
    }

    public final void setToolbarIcon(Drawable drawable) {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(drawable, "");
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.ColorUtils(drawable);
        }
        int i4 = FlutterError + 125;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setToolbarColor(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 81;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.IsEnabledMessageCompanion(new ColorDrawable(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{this, Integer.valueOf(i)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue()));
            int i5 = ColorUtilsCompanion + 47;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        }
    }

    public final void setToolbarColor(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.IsEnabledMessageCompanion(new ColorDrawable(Color.parseColor(str)));
            int i4 = ColorUtilsCompanion + 31;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
        int i6 = ColorUtilsCompanion + 97;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        int i = 2 % 2;
        Callback.onOptionsItemSelected_enter(item);
        try {
            Intrinsics.checkNotNullParameter(item, "");
            if (item.getItemId() == 16908332) {
                finish();
                int i2 = ColorUtilsCompanion + 15;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
            }
            boolean zOnOptionsItemSelected = super.onOptionsItemSelected(item);
            Callback.onOptionsItemSelected_exit();
            int i4 = ColorUtilsCompanion + 37;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return zOnOptionsItemSelected;
        } catch (Throwable th) {
            Callback.onOptionsItemSelected_exit();
            throw th;
        }
    }

    @Override // br.com.xp.base.BaseMvpView
    public void hideToolbarTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            getSupportActionBar();
            throw null;
        }
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.IsEnabledMessage("");
            int i3 = ColorUtilsCompanion + 49;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    @Override // br.com.xp.base.BaseMvpView
    public void showToolbarTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.IsEnabledMessage(this.toolbarTitle);
            int i4 = ColorUtilsCompanion + 85;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    @Override // br.com.xp.base.BaseMvpView
    public void showLoading() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 69;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        XPProgressDialog xPProgressDialog = this.xpProgressDialog;
        if (xPProgressDialog != null) {
            int i5 = i2 + 99;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            XPProgressDialog.show$default(xPProgressDialog, getSupportFragmentManager(), false, 0L, 0, 14, null);
            int i7 = FlutterError + 45;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
        }
    }

    @Override // br.com.xp.base.BaseMvpView
    public void hideLoadingNow() {
        XPProgressDialog xPProgressDialog;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 123;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            xPProgressDialog = this.xpProgressDialog;
            int i4 = 8 / 0;
            if (xPProgressDialog == null) {
                return;
            }
        } else {
            xPProgressDialog = this.xpProgressDialog;
            if (xPProgressDialog == null) {
                return;
            }
        }
        int i5 = i2 + 65;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        xPProgressDialog.dismissNow();
        if (i6 != 0) {
            int i7 = 15 / 0;
        }
    }

    @Override // br.com.xp.base.BaseMvpView
    public void hideLoading() {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        XPProgressDialog xPProgressDialog = this.xpProgressDialog;
        if (xPProgressDialog != null) {
            xPProgressDialog.dismiss();
            int i3 = ColorUtilsCompanion + 91;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 5 / 4;
            }
        }
        int i5 = ColorUtilsCompanion + 73;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xp.base.BaseMvpView
    public void showDefaultErrorView() {
        ViewFlipper viewFlipper;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            viewFlipper = (ViewFlipper) getWindow().getDecorView().getRootView().findViewWithTag("viewFlipper");
            int i3 = 46 / 0;
            if (viewFlipper == null) {
                return;
            }
        } else {
            viewFlipper = (ViewFlipper) getWindow().getDecorView().getRootView().findViewWithTag("viewFlipper");
            if (viewFlipper == null) {
                return;
            }
        }
        int i4 = FlutterError + 23;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        viewFlipper.setDisplayedChild(1);
    }

    @Override // br.com.xp.base.BaseMvpView
    public void hideDefaultErrorView() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ViewFlipper viewFlipper = (ViewFlipper) getWindow().getDecorView().getRootView().findViewWithTag("viewFlipper");
        if (viewFlipper != null) {
            int i4 = ColorUtilsCompanion + 29;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            viewFlipper.setDisplayedChild(0);
            int i6 = ColorUtilsCompanion + 45;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    @Override // br.com.xp.base.BaseMvpView
    public void setDefaultErrorViewText(String text) {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(text, "");
        TextView textView = (TextView) findViewById(R.id.ColorUtils);
        if (textView != null) {
            int i4 = FlutterError + 19;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            textView.setText(text);
        }
    }

    @Override // br.com.xp.base.BaseMvpView
    public void showEmptyView() {
        int i = 2 % 2;
        ViewFlipper viewFlipper = (ViewFlipper) getWindow().getDecorView().getRootView().findViewWithTag("viewFlipper");
        if (viewFlipper != null) {
            int i2 = ColorUtilsCompanion + 109;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            viewFlipper.setDisplayedChild(2);
        }
        int i4 = ColorUtilsCompanion + 75;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.base.BaseMvpView
    public void hideEmptyView() {
        int i = 2 % 2;
        ViewFlipper viewFlipper = (ViewFlipper) getWindow().getDecorView().getRootView().findViewWithTag("viewFlipper");
        if (viewFlipper != null) {
            int i2 = ColorUtilsCompanion + 15;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            viewFlipper.setDisplayedChild(0);
            int i4 = ColorUtilsCompanion + 61;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    @Override // br.com.xp.base.BaseMvpView
    public void setupDefaultErrorView(String text, Integer num) {
        TextView textView;
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(text, "");
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(text, "");
        if (num != null && (textView = (TextView) findViewById(R.id.ColorUtils)) != null) {
            int i3 = FlutterError + 87;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                textView.setTextColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{this, Integer.valueOf(num.intValue())}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
                throw null;
            }
            textView.setTextColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{this, Integer.valueOf(num.intValue())}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
        }
        TextView textView2 = (TextView) findViewById(R.id.ColorUtils);
        if (textView2 != null) {
            textView2.setText(text);
        }
        View viewFindViewById = findViewById(R.id.ColorUtilsCompanion);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.base.BaseActivity$$ExternalSyntheticLambda0
                private static int ColorUtils = 1;
                private static int ColorUtilsCompanion;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtils + 9;
                    ColorUtilsCompanion = i5 % 128;
                    if (i5 % 2 != 0) {
                        BaseActivity.m70$r8$lambda$28gSoO4151lHtirm2xO5SKDW2Q(this.f$0, view);
                        Object obj2 = null;
                        obj2.hashCode();
                        throw null;
                    }
                    BaseActivity.m70$r8$lambda$28gSoO4151lHtirm2xO5SKDW2Q(this.f$0, view);
                    int i6 = ColorUtils + 109;
                    ColorUtilsCompanion = i6 % 128;
                    int i7 = i6 % 2;
                }
            });
        }
    }

    private static final void setupDefaultErrorView$lambda$2(BaseActivity baseActivity, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(baseActivity, "");
        baseActivity.onTryAgainClicked();
        int i4 = FlutterError + 3;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public void onTryAgainClicked() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        hideDefaultErrorView();
        if (i3 == 0) {
            throw null;
        }
        int i4 = ColorUtilsCompanion + 59;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 7 / 0;
        }
    }

    public final void setColorStatusBar() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            getWindow().addFlags(Integer.MIN_VALUE);
            getWindow().clearFlags(67108864);
            getWindow().setStatusBarColor(-12303292);
            int i3 = ColorUtilsCompanion + 95;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().clearFlags(67108864);
        getWindow().setStatusBarColor(-12303292);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void handleIntent(Intent intent) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String action = intent.getAction();
        Uri data = intent.getData();
        if (Intrinsics.areEqual(action, "android.intent.action.VIEW")) {
            int i4 = FlutterError + 27;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            if (data != null) {
                IAdobe adobe = getAdobe();
                String string = data.toString();
                Intrinsics.checkNotNullExpressionValue(string, "");
                adobe.ColorUtilsCompanion(string);
            }
        }
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    protected final void setXpProgressDialog(XPProgressDialog xPProgressDialog) {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.xpProgressDialog = xPProgressDialog;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setAdobe(IAdobe iAdobe) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iAdobe, "");
        this.adobe = iAdobe;
        int i4 = ColorUtilsCompanion + 39;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 33 / 0;
        }
    }

    protected final XPProgressDialog getXpProgressDialog() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 25;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        XPProgressDialog xPProgressDialog = this.xpProgressDialog;
        int i5 = i2 + 3;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return xPProgressDialog;
    }

    protected final CompositeDisposable getCompositeDisposable() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 81;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        int i5 = i2 + 101;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 93 / 0;
        }
        return compositeDisposable;
    }

    /* JADX INFO: renamed from: instrumented$0$setupDefaultErrorView$-Ljava-lang-String-Ljava-lang-Integer--V */
    private static /* synthetic */ void m71xeb577e5c(BaseActivity baseActivity, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            setupDefaultErrorView$lambda$2(baseActivity, view);
            Callback.onClick_exit();
            int i4 = ColorUtilsCompanion + 111;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        int i = ColorUtils + 9;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$28gSoO4151lHtirm2xO-5SKDW2Q */
    public static /* synthetic */ void m70$r8$lambda$28gSoO4151lHtirm2xO5SKDW2Q(BaseActivity baseActivity, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        m71xeb577e5c(baseActivity, view);
        if (i3 != 0) {
            throw null;
        }
        int i4 = FlutterError + 111;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
