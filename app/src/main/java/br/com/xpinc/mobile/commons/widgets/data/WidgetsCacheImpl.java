package br.com.xpinc.mobile.commons.widgets.data;

import android.content.SharedPreferences;
import br.com.xpinc.mobile.commons.cache.ICache;
import br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt;
import br.com.xpinc.mobile.commons.widgets.presentation.builder.WidgetContent;
import java.io.IOException;
import java.util.Arrays;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/mobile/commons/widgets/data/WidgetsCacheImpl;", "Lbr/com/xpinc/mobile/commons/widgets/data/WidgetsCache;", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "p0", "Landroid/content/SharedPreferences;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/cache/ICache;Landroid/content/SharedPreferences;)V", "", "Lbr/com/xpinc/mobile/commons/widgets/presentation/builder/WidgetContent;", "FlutterError", "(Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/widgets/presentation/builder/WidgetContent;", "", "ColorUtilsCompanion", "(Ljava/lang/String;)V", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "ColorUtils", "Landroid/content/SharedPreferences;", "IsEnabledMessageCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WidgetsCacheImpl implements WidgetsCache {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SharedPreferences IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ICache ColorUtils;

    @Inject
    public WidgetsCacheImpl(ICache iCache, SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(iCache, "");
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        this.ColorUtils = iCache;
        this.IsEnabledMessageCompanion = sharedPreferences;
    }

    @Override // br.com.xpinc.mobile.commons.widgets.data.WidgetsCache
    public final WidgetContent FlutterError(String p0) throws IOException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        WidgetContent widgetContent = (WidgetContent) this.ColorUtils.ColorUtils(p0);
        if (widgetContent == null) {
            int i2 = WakelockPlusApiCompanion + 21;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            SharedPreferences sharedPreferences = this.IsEnabledMessageCompanion;
            String str = String.format("widget_content_%s", Arrays.copyOf(new Object[]{p0}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "");
            WidgetContent widgetContent2 = null;
            String string = sharedPreferences.getString(str, null);
            if (string != null) {
                int i4 = ColorUtilsCompanion + 7;
                WakelockPlusApiCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    MoshiUtilsKt.FlutterError().adapter(WidgetContent.class).lenient().fromJson(string);
                    throw null;
                }
                Object objFromJson = MoshiUtilsKt.FlutterError().adapter(WidgetContent.class).lenient().fromJson(string);
                if (objFromJson == null) {
                    StringBuilder sb = new StringBuilder("Could not parse json data: ");
                    sb.append(string);
                    sb.append(".\nTo object: ");
                    sb.append(WidgetContent.class);
                    throw new IOException(sb.toString());
                }
                widgetContent2 = (WidgetContent) objFromJson;
            }
            widgetContent = widgetContent2;
            if (widgetContent != null) {
                this.ColorUtils.ColorUtils(p0, widgetContent);
                int i5 = WakelockPlusApiCompanion + 61;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        }
        return widgetContent;
    }

    @Override // br.com.xpinc.mobile.commons.widgets.data.WidgetsCache
    public final void ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 115;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtils.IsEnabledMessageCompanion(p0);
            int i3 = 90 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtils.IsEnabledMessageCompanion(p0);
        }
        int i4 = ColorUtilsCompanion + 23;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 74 / 0;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/widgets/data/WidgetsCacheImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = IsEnabledMessageCompanion + 17;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
