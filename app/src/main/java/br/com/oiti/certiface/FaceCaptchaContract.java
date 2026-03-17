package br.com.oiti.certiface;

import android.graphics.Bitmap;
import br.com.oiti.certiface.data.model.challenge.CaptchaResponse;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003"}, d2 = {"Lbr/com/oiti/certiface/FaceCaptchaContract;", "", "Presenter", "View"}, k = 1, mv = {1, 4, 2})
public interface FaceCaptchaContract {

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J#\u0010\u0006\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\t"}, d2 = {"Lbr/com/oiti/certiface/FaceCaptchaContract$Presenter;", "", "Lkotlin/Function1;", "", "", "p0", "IsEnabledMessageCompanion", "(Lkotlin/jvm/functions/Function1;)V", "ColorUtils", "()V", "ColorUtilsCompanion", "IsEnabledMessage"}, k = 1, mv = {1, 4, 2})
    public interface Presenter {
        void ColorUtils();

        void ColorUtilsCompanion();

        void IsEnabledMessage();

        void IsEnabledMessageCompanion(Function1<? super String, Unit> p0);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\t\u001a\u00020\u000bH&¢\u0006\u0004\b\t\u0010\fJ\u0019\u0010\r\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\r\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0004\b\t\u0010\u0011J\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0004\b\u0003\u0010\u0011J;\u0010\t\u001a\u00020\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00020\u00122\u0016\u0010\u0016\u001a\u0012\u0012\b\u0012\u00060\u0014j\u0002`\u0015\u0012\u0004\u0012\u00020\u00020\u0012H&¢\u0006\u0004\b\t\u0010\u0017"}, d2 = {"Lbr/com/oiti/certiface/FaceCaptchaContract$View;", "", "", "IsEnabledMessageCompanion", "()V", "FlutterError", "ColorUtilsCompanion", "Lbr/com/oiti/certiface/data/model/challenge/CaptchaResponse;", "p0", "IsEnabledMessage", "(Lbr/com/oiti/certiface/data/model/challenge/CaptchaResponse;)V", "", "()I", "ColorUtils", "(Ljava/lang/Integer;)V", "WakelockPlusApiCompanion", "Landroid/graphics/Bitmap;", "(Landroid/graphics/Bitmap;)V", "Lkotlin/Function1;", "", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "p1", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V"}, k = 1, mv = {1, 4, 2})
    public interface View {
        void ColorUtils();

        void ColorUtils(Integer p0);

        void ColorUtilsCompanion();

        void FlutterError();

        int IsEnabledMessage();

        void IsEnabledMessage(Bitmap p0);

        void IsEnabledMessage(CaptchaResponse p0);

        void IsEnabledMessage(Function1<? super byte[], Unit> p0, Function1<? super Exception, Unit> p1);

        void IsEnabledMessageCompanion();

        void IsEnabledMessageCompanion(Bitmap p0);

        void WakelockPlusApiCompanion();
    }
}
