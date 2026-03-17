package androidx.core.app;

import android.app.Person;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class Person {
    boolean ColorUtils;
    IconCompat ColorUtilsCompanion;
    CharSequence FlutterError;
    String IsEnabledMessage;
    boolean IsEnabledMessageCompanion;
    String WakelockPlusApiCompanion;

    /* JADX INFO: loaded from: classes6.dex */
    public static class Builder {
    }

    public final Bundle ColorUtilsCompanion() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("name", this.FlutterError);
        IconCompat iconCompat = this.ColorUtilsCompanion;
        bundle.putBundle("icon", iconCompat != null ? iconCompat.Messages_gKt() : null);
        bundle.putString("uri", this.WakelockPlusApiCompanion);
        bundle.putString(Constants.KEY, this.IsEnabledMessage);
        bundle.putBoolean("isBot", this.IsEnabledMessageCompanion);
        bundle.putBoolean("isImportant", this.ColorUtils);
        return bundle;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof Person)) {
            return false;
        }
        Person person = (Person) obj;
        String str = this.IsEnabledMessage;
        String str2 = person.IsEnabledMessage;
        if (str == null && str2 == null) {
            return Objects.equals(Objects.toString(this.FlutterError), Objects.toString(person.FlutterError)) && Objects.equals(this.WakelockPlusApiCompanion, person.WakelockPlusApiCompanion) && Objects.equals(Boolean.valueOf(this.IsEnabledMessageCompanion), Boolean.valueOf(person.IsEnabledMessageCompanion)) && Objects.equals(Boolean.valueOf(this.ColorUtils), Boolean.valueOf(person.ColorUtils));
        }
        return Objects.equals(str, str2);
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api22Impl {
        private Api22Impl() {
        }
    }

    static class Api28Impl {
        private Api28Impl() {
        }

        static android.app.Person ig_(Person person) {
            return new Person.Builder().setName(person.FlutterError).setIcon(person.ColorUtilsCompanion != null ? person.ColorUtilsCompanion.WakelockPlusApiCompanion() : null).setUri(person.WakelockPlusApiCompanion).setKey(person.IsEnabledMessage).setBot(person.IsEnabledMessageCompanion).setImportant(person.ColorUtils).build();
        }
    }

    public int hashCode() {
        String str = this.IsEnabledMessage;
        return str != null ? str.hashCode() : Objects.hash(this.FlutterError, this.WakelockPlusApiCompanion, Boolean.valueOf(this.IsEnabledMessageCompanion), Boolean.valueOf(this.ColorUtils));
    }
}
