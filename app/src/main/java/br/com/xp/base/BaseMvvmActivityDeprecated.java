package br.com.xp.base;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentManager;
import br.com.xp.components.XPProgressDialog;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.callback.Callback;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import io.reactivex.disposables.CompositeDisposable;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "Use commons BaseMvvmActivity from base library")
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000 B2\u00020\u0001:\u0001BB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u000b\u0010\u0011J\u001f\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u000b\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\r¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001a\u0010\u001eJ\u0015\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\r¢\u0006\u0004\b \u0010\u001bJ\u0015\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u000f¢\u0006\u0004\b \u0010\u0018J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0006¢\u0006\u0004\b&\u0010\u0003J\r\u0010'\u001a\u00020\u0006¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b(\u0010\u0003J\u000f\u0010)\u001a\u00020\u0006H\u0016¢\u0006\u0004\b)\u0010\u0003J\u000f\u0010*\u001a\u00020\u0006H\u0016¢\u0006\u0004\b*\u0010\u0003J\u000f\u0010+\u001a\u00020\u0006H\u0016¢\u0006\u0004\b+\u0010\u0003J\r\u0010,\u001a\u00020\u0006¢\u0006\u0004\b,\u0010\u0003J\u0015\u0010.\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u000f¢\u0006\u0004\b.\u0010\u0018J\r\u0010/\u001a\u00020\u0006¢\u0006\u0004\b/\u0010\u0003J\r\u00100\u001a\u00020\u0006¢\u0006\u0004\b0\u0010\u0003J!\u00101\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u000f2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0006H\u0016¢\u0006\u0004\b3\u0010\u0003R$\u00105\u001a\u0004\u0018\u0001048\u0005@\u0005X\u0084\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u0016\u0010;\u001a\u00020\u000f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u001a\u0010>\u001a\u00020=8\u0005X\u0085\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A"}, d2 = {"Lbr/com/xp/base/BaseMvvmActivityDeprecated;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroidx/appcompat/widget/Toolbar;", "toolbar", "setSupportActionBar", "(Landroidx/appcompat/widget/Toolbar;)V", "", "type", "", "title", "(Landroidx/appcompat/widget/Toolbar;ILjava/lang/String;)V", "(Landroidx/appcompat/widget/Toolbar;Ljava/lang/String;)V", "setToolbarType", "(ILandroidx/appcompat/widget/Toolbar;)V", "resId", "paintIconAccordingTheme", "setToolbarTitle", "(Ljava/lang/String;)V", "icon", "setToolbarIcon", "(I)V", "Landroid/graphics/drawable/Drawable;", "drawable", "(Landroid/graphics/drawable/Drawable;)V", TtmlNode.ATTR_TTS_COLOR, "setToolbarColor", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "hideToolbarTitle", "showToolbarTitle", "showLoading", "hideLoadingNow", "hideLoading", "showDefaultErrorView", "hideDefaultErrorView", "text", "setDefaultErrorViewText", "showEmptyView", "hideEmptyView", "setupDefaultErrorView", "(Ljava/lang/String;Ljava/lang/Integer;)V", "onTryAgainClicked", "Lbr/com/xp/components/XPProgressDialog;", "xpProgressDialog", "Lbr/com/xp/components/XPProgressDialog;", "getXpProgressDialog", "()Lbr/com/xp/components/XPProgressDialog;", "setXpProgressDialog", "(Lbr/com/xp/components/XPProgressDialog;)V", "toolbarTitle", "Ljava/lang/String;", "Lio/reactivex/disposables/CompositeDisposable;", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "getCompositeDisposable", "()Lio/reactivex/disposables/CompositeDisposable;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class BaseMvvmActivityDeprecated extends BaseMvvmActivity {
    public static final int CONTENT_VIEW = 0;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int EMPTY_VIEW = 2;
    public static final int ERROR_VIEW = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    public static final int TYPE_BACK = 0;
    public static final int TYPE_CLOSE = 1;
    private XPProgressDialog xpProgressDialog;
    private String toolbarTitle = "";
    private final CompositeDisposable compositeDisposable = new CompositeDisposable();

    @Inject
    public BaseMvvmActivityDeprecated() {
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0087T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0087T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0087T¢\u0006\u0006\n\u0004\b\n\u0010\u0006"}, d2 = {"Lbr/com/xp/base/BaseMvvmActivityDeprecated$Companion;", "", "<init>", "()V", "", "TYPE_BACK", "I", "TYPE_CLOSE", "CONTENT_VIEW", "ERROR_VIEW", "EMPTY_VIEW"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        int i = 2 % 2;
        super.onCreate(savedInstanceState);
        this.xpProgressDialog = new XPProgressDialog();
        int i2 = FlutterError + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public void setSupportActionBar(Toolbar toolbar) {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        setSupportActionBar(toolbar, "");
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = FlutterError + 77;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 36 / 0;
        }
    }

    public static /* synthetic */ void setSupportActionBar$default(BaseMvvmActivityDeprecated baseMvvmActivityDeprecated, Toolbar toolbar, int i, String str, int i2, Object obj) {
        int i3 = 2 % 2;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSupportActionBar");
        }
        int i4 = FlutterError + 79;
        int i5 = i4 % 128;
        IsEnabledMessageCompanion = i5;
        if (i4 % 2 != 0 ? (i2 & 2) != 0 : (i2 & 5) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            int i6 = i5 + 1;
            int i7 = i6 % 128;
            FlutterError = i7;
            int i8 = i6 % 2;
            int i9 = i7 + 105;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            str = "";
        }
        baseMvvmActivityDeprecated.setSupportActionBar(toolbar, i, str);
    }

    public final void setSupportActionBar(Toolbar toolbar, int type, String title) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        super.setSupportActionBar(toolbar);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.ColorUtilsCompanion(true);
        }
        ActionBar supportActionBar2 = getSupportActionBar();
        if (supportActionBar2 != null) {
            int i4 = FlutterError + 95;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                supportActionBar2.WakelockPlusApi();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            supportActionBar2.WakelockPlusApi();
        }
        setToolbarType(type, toolbar);
        setToolbarTitle(title);
        int i5 = FlutterError + 13;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 24 / 0;
        }
    }

    public final void setSupportActionBar(Toolbar toolbar, String title) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        super.setSupportActionBar(toolbar);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            int i2 = IsEnabledMessageCompanion + 65;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                supportActionBar.ColorUtilsCompanion(false);
            } else {
                supportActionBar.ColorUtilsCompanion(true);
            }
        }
        ActionBar supportActionBar2 = getSupportActionBar();
        if (supportActionBar2 != null) {
            int i3 = FlutterError + 113;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            supportActionBar2.WakelockPlusApi();
        }
        setToolbarTitle(title);
    }

    public final void setToolbarType(int type, Toolbar toolbar) {
        int i = 2 % 2;
        if (type != 0) {
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 95;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            if (type == 1) {
                int i5 = i2 + 15;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    paintIconAccordingTheme(R.drawable.ColorUtils, toolbar);
                    return;
                } else {
                    paintIconAccordingTheme(R.drawable.ColorUtils, toolbar);
                    throw null;
                }
            }
            return;
        }
        paintIconAccordingTheme(R.drawable.IsEnabledMessage, toolbar);
    }

    private final void paintIconAccordingTheme(int resId, Toolbar toolbar) {
        Boolean boolValueOf;
        Resources.Theme theme;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 29 / 0;
            if (toolbar == null) {
                return;
            }
        } else if (toolbar == null) {
            return;
        }
        TypedValue typedValue = new TypedValue();
        Context context = toolbar.getContext();
        Object obj = null;
        if (context == null || (theme = context.getTheme()) == null) {
            boolValueOf = null;
        } else {
            int i4 = IsEnabledMessageCompanion + 63;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            boolValueOf = Boolean.valueOf(theme.resolveAttribute(R.attr.FlutterError, typedValue, true));
        }
        Drawable drawableIsEnabledMessageCompanion = ContextExtensionKt.IsEnabledMessageCompanion(this, resId);
        if (boolValueOf != null && boolValueOf.booleanValue()) {
            int i6 = IsEnabledMessageCompanion + 105;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            if (drawableIsEnabledMessageCompanion != null) {
                Context context2 = toolbar.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "");
                drawableIsEnabledMessageCompanion.setColorFilter(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context2, Integer.valueOf(typedValue.resourceId)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue(), PorterDuff.Mode.SRC_ATOP);
                setToolbarIcon(drawableIsEnabledMessageCompanion);
                return;
            }
        }
        setToolbarIcon(resId);
    }

    public final void setToolbarTitle(String title) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        this.toolbarTitle = title;
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            int i4 = FlutterError + 91;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            supportActionBar.IsEnabledMessage(this.toolbarTitle);
        }
        int i6 = FlutterError + 31;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setToolbarIcon(int icon) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            int i4 = FlutterError + 99;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            supportActionBar.ColorUtils(ContextExtensionKt.IsEnabledMessageCompanion(this, icon));
            if (i5 == 0) {
                throw null;
            }
        }
    }

    public final void setToolbarIcon(Drawable drawable) {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(drawable, "");
            getSupportActionBar();
            throw null;
        }
        Intrinsics.checkNotNullParameter(drawable, "");
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.ColorUtils(drawable);
            int i3 = IsEnabledMessageCompanion + 99;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        }
        int i5 = IsEnabledMessageCompanion + 33;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setToolbarColor(int color) {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            getSupportActionBar();
            obj.hashCode();
            throw null;
        }
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.IsEnabledMessageCompanion(new ColorDrawable(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{this, Integer.valueOf(color)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue()));
        }
        int i3 = IsEnabledMessageCompanion + 81;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    public final void setToolbarColor(String color) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(color, "");
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.IsEnabledMessageCompanion(new ColorDrawable(Color.parseColor(color)));
            int i4 = FlutterError + 77;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        IsEnabledMessageCompanion = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                Callback.onOptionsItemSelected_enter(item);
                Intrinsics.checkNotNullParameter(item, "");
                item.getItemId();
                throw null;
            }
            Callback.onOptionsItemSelected_enter(item);
            Intrinsics.checkNotNullParameter(item, "");
            if (item.getItemId() == 16908332) {
                int i3 = FlutterError + 19;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                finish();
                int i5 = FlutterError + 17;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
            return super.onOptionsItemSelected(item);
        } finally {
            Callback.onOptionsItemSelected_exit();
        }
    }

    public final void hideToolbarTitle() {
        int i = 2 % 2;
        ActionBar supportActionBar = getSupportActionBar();
        Object obj = null;
        if (supportActionBar != null) {
            int i2 = FlutterError + 55;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            supportActionBar.IsEnabledMessage("");
            if (i3 == 0) {
                obj.hashCode();
                throw null;
            }
        }
        int i4 = FlutterError + 17;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void showToolbarTitle() {
        int i = 2 % 2;
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            int i2 = IsEnabledMessageCompanion + 63;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                supportActionBar.IsEnabledMessage(this.toolbarTitle);
                int i3 = 29 / 0;
            } else {
                supportActionBar.IsEnabledMessage(this.toolbarTitle);
            }
        }
        int i4 = FlutterError + 5;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public void showLoading() {
        boolean z;
        long j;
        int i;
        int i2;
        int i3 = 2 % 2;
        int i4 = IsEnabledMessageCompanion;
        int i5 = i4 + 115;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        XPProgressDialog xPProgressDialog = this.xpProgressDialog;
        if (xPProgressDialog != null) {
            int i7 = i4 + 87;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            if (i8 != 0) {
                z = true;
                j = 0;
                i = 0;
                i2 = 15;
            } else {
                z = false;
                j = 0;
                i = 0;
                i2 = 14;
            }
            XPProgressDialog.show$default(xPProgressDialog, supportFragmentManager, z, j, i, i2, null);
        }
    }

    public void hideLoadingNow() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 51;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        XPProgressDialog xPProgressDialog = this.xpProgressDialog;
        if (xPProgressDialog != null) {
            int i5 = i2 + 49;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            xPProgressDialog.dismissNow();
        }
        int i7 = FlutterError + 51;
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
    }

    public void hideLoading() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 49;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        XPProgressDialog xPProgressDialog = this.xpProgressDialog;
        if (xPProgressDialog != null) {
            int i4 = i2 + 85;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            xPProgressDialog.dismiss();
            if (i5 != 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }
    }

    public void showDefaultErrorView() {
        ViewFlipper viewFlipper;
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            viewFlipper = (ViewFlipper) getWindow().getDecorView().getRootView().findViewWithTag("viewFlipper");
            int i3 = 61 / 0;
            if (viewFlipper == null) {
                return;
            }
        } else {
            viewFlipper = (ViewFlipper) getWindow().getDecorView().getRootView().findViewWithTag("viewFlipper");
            if (viewFlipper == null) {
                return;
            }
        }
        viewFlipper.setDisplayedChild(1);
        int i4 = FlutterError + 59;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void hideDefaultErrorView() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ViewFlipper viewFlipper = (ViewFlipper) getWindow().getDecorView().getRootView().findViewWithTag("viewFlipper");
        if (viewFlipper != null) {
            int i4 = FlutterError + 81;
            IsEnabledMessageCompanion = i4 % 128;
            viewFlipper.setDisplayedChild(i4 % 2 == 0 ? 1 : 0);
        }
        int i5 = FlutterError + 11;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setDefaultErrorViewText(String text) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(text, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(text, "");
        TextView textView = (TextView) findViewById(R.id.ColorUtils);
        if (textView != null) {
            int i3 = IsEnabledMessageCompanion + 21;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            textView.setText(text);
            if (i4 != 0) {
                int i5 = 78 / 0;
            }
        }
    }

    public final void showEmptyView() {
        ViewFlipper viewFlipper;
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            viewFlipper = (ViewFlipper) getWindow().getDecorView().getRootView().findViewWithTag("viewFlipper");
            int i3 = 33 / 0;
            if (viewFlipper == null) {
                return;
            }
        } else {
            viewFlipper = (ViewFlipper) getWindow().getDecorView().getRootView().findViewWithTag("viewFlipper");
            if (viewFlipper == null) {
                return;
            }
        }
        int i4 = IsEnabledMessageCompanion + 55;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        viewFlipper.setDisplayedChild(2);
        int i6 = IsEnabledMessageCompanion + 23;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void hideEmptyView() {
        int i = 2 % 2;
        ViewFlipper viewFlipper = (ViewFlipper) getWindow().getDecorView().getRootView().findViewWithTag("viewFlipper");
        if (viewFlipper != null) {
            int i2 = FlutterError + 11;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            viewFlipper.setDisplayedChild(0);
        }
        int i4 = IsEnabledMessageCompanion + 27;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001a, code lost:
    
        r1 = r1 + 57;
        br.com.xp.base.BaseMvvmActivityDeprecated.FlutterError = r1 % 128;
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if ((r1 % 2) != 0) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0026, code lost:
    
        r4.setupDefaultErrorView(r5, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0029, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0031, code lost:
    
        throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setupDefaultErrorView");
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r8 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        if (r8 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0018, code lost:
    
        if ((r7 & 2) == 0) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void setupDefaultErrorView$default(br.com.xp.base.BaseMvvmActivityDeprecated r4, java.lang.String r5, java.lang.Integer r6, int r7, java.lang.Object r8) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.base.BaseMvvmActivityDeprecated.IsEnabledMessageCompanion
            int r2 = r1 + 17
            int r3 = r2 % 128
            br.com.xp.base.BaseMvvmActivityDeprecated.FlutterError = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L15
            r2 = 29
            int r2 = r2 / 0
            if (r8 != 0) goto L2a
            goto L17
        L15:
            if (r8 != 0) goto L2a
        L17:
            r7 = r7 & r0
            if (r7 == 0) goto L26
            int r1 = r1 + 57
            int r6 = r1 % 128
            br.com.xp.base.BaseMvvmActivityDeprecated.FlutterError = r6
            int r1 = r1 % r0
            r6 = 0
            if (r1 != 0) goto L25
            goto L26
        L25:
            throw r6
        L26:
            r4.setupDefaultErrorView(r5, r6)
            return
        L2a:
            java.lang.UnsupportedOperationException r4 = new java.lang.UnsupportedOperationException
            java.lang.String r5 = "Super calls with default arguments not supported in this target, function: setupDefaultErrorView"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.base.BaseMvvmActivityDeprecated.setupDefaultErrorView$default(br.com.xp.base.BaseMvvmActivityDeprecated, java.lang.String, java.lang.Integer, int, java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034 A[PHI: r1
      0x0034: PHI (r1v13 android.widget.TextView) = (r1v12 android.widget.TextView), (r1v18 android.widget.TextView) binds: [B:10:0x0032, B:7:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setupDefaultErrorView(java.lang.String r12, java.lang.Integer r13) {
        /*
            r11 = this;
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r1)
            if (r13 == 0) goto L69
            int r1 = br.com.xp.base.BaseMvvmActivityDeprecated.FlutterError
            int r1 = r1 + 65
            int r2 = r1 % 128
            br.com.xp.base.BaseMvvmActivityDeprecated.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L27
            r1 = r13
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = br.com.xp.base.R.id.ColorUtils
            android.view.View r1 = r11.findViewById(r1)
            android.widget.TextView r1 = (android.widget.TextView) r1
            r3 = 58
            int r3 = r3 / r2
            if (r1 == 0) goto L69
            goto L34
        L27:
            r1 = r13
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = br.com.xp.base.R.id.ColorUtils
            android.view.View r1 = r11.findViewById(r1)
            android.widget.TextView r1 = (android.widget.TextView) r1
            if (r1 == 0) goto L69
        L34:
            r3 = r11
            android.content.Context r3 = (android.content.Context) r3
            int r13 = r13.intValue()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            java.lang.Object[] r4 = new java.lang.Object[r0]
            r4[r2] = r3
            r2 = 1
            r4[r2] = r13
            int r7 = com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout.ColorUtilsCompanion()
            int r5 = com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout.ColorUtilsCompanion()
            int r8 = com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout.ColorUtilsCompanion()
            int r9 = com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout.ColorUtilsCompanion()
            r6 = -583054264(0xffffffffdd3f4c48, float:-8.615295E17)
            r10 = 583054265(0x22c0b3b9, float:5.2231993E-18)
            java.lang.Object r13 = br.com.xp.shared.extensions.ContextExtensionKt.IsEnabledMessage(r4, r5, r6, r7, r8, r9, r10)
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r13 = r13.intValue()
            r1.setTextColor(r13)
        L69:
            int r13 = br.com.xp.base.R.id.ColorUtils
            android.view.View r13 = r11.findViewById(r13)
            android.widget.TextView r13 = (android.widget.TextView) r13
            if (r13 == 0) goto L81
            int r1 = br.com.xp.base.BaseMvvmActivityDeprecated.IsEnabledMessageCompanion
            int r1 = r1 + 81
            int r2 = r1 % 128
            br.com.xp.base.BaseMvvmActivityDeprecated.FlutterError = r2
            int r1 = r1 % r0
            java.lang.CharSequence r12 = (java.lang.CharSequence) r12
            r13.setText(r12)
        L81:
            int r12 = br.com.xp.base.R.id.ColorUtilsCompanion
            android.view.View r12 = r11.findViewById(r12)
            if (r12 == 0) goto L9a
            br.com.xp.base.BaseMvvmActivityDeprecated$$ExternalSyntheticLambda0 r13 = new br.com.xp.base.BaseMvvmActivityDeprecated$$ExternalSyntheticLambda0
            r13.<init>()
            r12.setOnClickListener(r13)
            int r12 = br.com.xp.base.BaseMvvmActivityDeprecated.IsEnabledMessageCompanion
            int r12 = r12 + 57
            int r13 = r12 % 128
            br.com.xp.base.BaseMvvmActivityDeprecated.FlutterError = r13
            int r12 = r12 % r0
        L9a:
            int r12 = br.com.xp.base.BaseMvvmActivityDeprecated.IsEnabledMessageCompanion
            int r12 = r12 + 43
            int r13 = r12 % 128
            br.com.xp.base.BaseMvvmActivityDeprecated.FlutterError = r13
            int r12 = r12 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.base.BaseMvvmActivityDeprecated.setupDefaultErrorView(java.lang.String, java.lang.Integer):void");
    }

    private static final void setupDefaultErrorView$lambda$2(BaseMvvmActivityDeprecated baseMvvmActivityDeprecated, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(baseMvvmActivityDeprecated, "");
        baseMvvmActivityDeprecated.onTryAgainClicked();
        int i4 = IsEnabledMessageCompanion + 51;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public void onTryAgainClicked() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        hideDefaultErrorView();
        int i4 = FlutterError + 105;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    protected final void setXpProgressDialog(XPProgressDialog xPProgressDialog) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.xpProgressDialog = xPProgressDialog;
        if (i3 != 0) {
            throw null;
        }
    }

    public final XPProgressDialog getXpProgressDialog() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 109;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        XPProgressDialog xPProgressDialog = this.xpProgressDialog;
        int i4 = i2 + 119;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return xPProgressDialog;
    }

    protected final CompositeDisposable getCompositeDisposable() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        int i5 = i3 + 123;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 31 / 0;
        }
        return compositeDisposable;
    }

    /* JADX INFO: renamed from: instrumented$0$setupDefaultErrorView$-Ljava-lang-String-Ljava-lang-Integer--V, reason: not valid java name */
    private static /* synthetic */ void m74xeb577e5c(BaseMvvmActivityDeprecated baseMvvmActivityDeprecated, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            setupDefaultErrorView$lambda$2(baseMvvmActivityDeprecated, view);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 113;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        int i = ColorUtils + 51;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void $r8$lambda$W0t1wPf1kdwV2SGiHwBtcvfz9w8(BaseMvvmActivityDeprecated baseMvvmActivityDeprecated, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        m74xeb577e5c(baseMvvmActivityDeprecated, view);
        int i4 = IsEnabledMessageCompanion + 77;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }
}
