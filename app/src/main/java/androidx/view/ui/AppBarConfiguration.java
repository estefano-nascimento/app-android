package androidx.view.ui;

import androidx.customview.widget.Openable;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u0011\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\f\u0010\u0010"}, d2 = {"Landroidx/navigation/ui/AppBarConfiguration;", "", "Landroidx/navigation/ui/AppBarConfiguration$OnNavigateUpListener;", "IsEnabledMessage", "Landroidx/navigation/ui/AppBarConfiguration$OnNavigateUpListener;", "ColorUtils", "()Landroidx/navigation/ui/AppBarConfiguration$OnNavigateUpListener;", "Landroidx/customview/widget/Openable;", "ColorUtilsCompanion", "Landroidx/customview/widget/Openable;", "FlutterError", "()Landroidx/customview/widget/Openable;", "IsEnabledMessageCompanion", "", "", "Ljava/util/Set;", "()Ljava/util/Set;", "Builder", "OnNavigateUpListener"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppBarConfiguration {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Set<Integer> FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Openable IsEnabledMessageCompanion;
    private final OnNavigateUpListener IsEnabledMessage;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\u0018\u00002\u00020\u0001"}, d2 = {"Landroidx/navigation/ui/AppBarConfiguration$Builder;", ""}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Builder {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/navigation/ui/AppBarConfiguration$OnNavigateUpListener;", "", "", "FlutterError", "()Z"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface OnNavigateUpListener {
        boolean FlutterError();
    }

    public final Set<Integer> IsEnabledMessageCompanion() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final Openable getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final OnNavigateUpListener getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }
}
