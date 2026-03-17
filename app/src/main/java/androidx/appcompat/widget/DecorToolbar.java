package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.core.view.ViewPropertyAnimatorCompat;

/* JADX INFO: loaded from: classes2.dex */
public interface DecorToolbar {
    boolean ArtificialStackFrames();

    void ColorUtils();

    void ColorUtils(int i);

    void ColorUtils(Drawable drawable);

    void ColorUtils(CharSequence charSequence);

    Context ColorUtilsCompanion();

    void ColorUtilsCompanion(int i);

    void ColorUtilsCompanion(MenuPresenter.Callback callback, MenuBuilder.Callback callback2);

    void ColorUtilsCompanion(ScrollingTabContainerView scrollingTabContainerView);

    void FlutterError(int i);

    void FlutterError(Drawable drawable);

    void FlutterError(CharSequence charSequence);

    boolean FlutterError();

    int IsEnabledMessage();

    ViewPropertyAnimatorCompat IsEnabledMessage(int i, long j);

    void IsEnabledMessage(int i);

    void IsEnabledMessage(Menu menu, MenuPresenter.Callback callback);

    void IsEnabledMessage(Window.Callback callback);

    void IsEnabledMessage(CharSequence charSequence);

    void IsEnabledMessage(boolean z);

    void IsEnabledMessageCompanion();

    void IsEnabledMessageCompanion(int i);

    void IsEnabledMessageCompanion(Drawable drawable);

    ViewGroup Messages_gKt();

    boolean ToggleMessage();

    int ToggleMessageCompanion();

    int WakelockPlusApi();

    boolean WakelockPlusApiCodec();

    Menu WakelockPlusApiCompanion();

    void WakelockPlusApiCompanion(int i);

    boolean WakelockPlusApiCompanionExternalSyntheticLambda0();

    boolean WakelockPlusApiCompanionExternalSyntheticLambda1();

    void WakelockPlusApiCompanioncodec2();
}
