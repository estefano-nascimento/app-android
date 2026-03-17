package androidx.compose.material3;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeftKt;
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRightKt;
import androidx.compose.material.icons.filled.DateRangeKt;
import androidx.compose.material.icons.filled.EditKt;
import androidx.compose.material3.Strings;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public final class ComposableSingletons$DatePickerKt {
    public static final ComposableSingletons$DatePickerKt IsEnabledMessage = new ComposableSingletons$DatePickerKt();
    public static Function2<Composer, Integer, Unit> IsEnabledMessageCompanion = ComposableLambdaKt.FlutterError(1244569435, false, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ComposableSingletons$DatePickerKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
            IsEnabledMessageCompanion(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void IsEnabledMessageCompanion(Composer composer, int i) {
            if ((i & 3) != 2 || !composer.ICustomTabsServiceDefault()) {
                Icons.Filled filled = Icons.Filled.INSTANCE;
                ImageVector imageVectorIsEnabledMessageCompanion = EditKt.IsEnabledMessageCompanion();
                Strings.Companion companion = Strings.INSTANCE;
                IconKt.IsEnabledMessage(imageVectorIsEnabledMessageCompanion, Strings_androidKt.IsEnabledMessage(Strings.ColorUtilsCompanion(R.string.ICustomTabsCallback_Parcel), composer), null, 0L, composer, 0, 12);
                return;
            }
            composer.ICustomTabsCallbackStub();
        }
    });
    public static Function2<Composer, Integer, Unit> ColorUtilsCompanion = ComposableLambdaKt.FlutterError(668820324, false, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ComposableSingletons$DatePickerKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
            FlutterError(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void FlutterError(Composer composer, int i) {
            if ((i & 3) != 2 || !composer.ICustomTabsServiceDefault()) {
                Icons.Filled filled = Icons.Filled.INSTANCE;
                ImageVector imageVectorFlutterError = DateRangeKt.FlutterError();
                Strings.Companion companion = Strings.INSTANCE;
                IconKt.IsEnabledMessage(imageVectorFlutterError, Strings_androidKt.IsEnabledMessage(Strings.ColorUtilsCompanion(R.string._BOUNDARY), composer), null, 0L, composer, 0, 12);
                return;
            }
            composer.ICustomTabsCallbackStub();
        }
    });
    public static Function2<Composer, Integer, Unit> ColorUtils = ComposableLambdaKt.FlutterError(1233169686, false, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ComposableSingletons$DatePickerKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
            FlutterError(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void FlutterError(Composer composer, int i) {
            if ((i & 3) != 2 || !composer.ICustomTabsServiceDefault()) {
                Icons.AutoMirrored.Filled filled = Icons.AutoMirrored.Filled.INSTANCE;
                ImageVector imageVectorColorUtilsCompanion = KeyboardArrowLeftKt.ColorUtilsCompanion();
                Strings.Companion companion = Strings.INSTANCE;
                IconKt.IsEnabledMessage(imageVectorColorUtilsCompanion, Strings_androidKt.IsEnabledMessage(Strings.ColorUtilsCompanion(R.string.ICustomTabsCallbackStubProxy), composer), null, 0L, composer, 0, 12);
                return;
            }
            composer.ICustomTabsCallbackStub();
        }
    });
    public static Function2<Composer, Integer, Unit> FlutterError = ComposableLambdaKt.FlutterError(412350847, false, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ComposableSingletons$DatePickerKt$lambda-4$1
        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
            IsEnabledMessage(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void IsEnabledMessage(Composer composer, int i) {
            if ((i & 3) != 2 || !composer.ICustomTabsServiceDefault()) {
                Icons.AutoMirrored.Filled filled = Icons.AutoMirrored.Filled.INSTANCE;
                ImageVector imageVectorColorUtils = KeyboardArrowRightKt.ColorUtils();
                Strings.Companion companion = Strings.INSTANCE;
                IconKt.IsEnabledMessage(imageVectorColorUtils, Strings_androidKt.IsEnabledMessage(Strings.ColorUtilsCompanion(R.string.ICustomTabsService), composer), null, 0L, composer, 0, 12);
                return;
            }
            composer.ICustomTabsCallbackStub();
        }
    });

    public static Function2<Composer, Integer, Unit> ColorUtilsCompanion() {
        return FlutterError;
    }

    public static Function2<Composer, Integer, Unit> ColorUtils() {
        return ColorUtils;
    }

    public static Function2<Composer, Integer, Unit> IsEnabledMessage() {
        return ColorUtilsCompanion;
    }

    public static Function2<Composer, Integer, Unit> FlutterError() {
        return IsEnabledMessageCompanion;
    }
}
