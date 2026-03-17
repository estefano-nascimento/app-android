package androidx.core.app;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class TaskStackBuilder implements Iterable<Intent> {
    public final Context ColorUtils;
    public final ArrayList<Intent> FlutterError = new ArrayList<>();

    /* JADX INFO: loaded from: classes.dex */
    public interface SupportParentable {
        Intent getSupportParentActivityIntent();
    }

    private TaskStackBuilder(Context context) {
        this.ColorUtils = context;
    }

    public static TaskStackBuilder ColorUtilsCompanion(Context context) {
        return new TaskStackBuilder(context);
    }

    public final TaskStackBuilder ColorUtils(Intent intent) {
        ComponentName component = intent.getComponent();
        if (component == null) {
            component = intent.resolveActivity(this.ColorUtils.getPackageManager());
        }
        if (component != null) {
            ColorUtils(component);
        }
        this.FlutterError.add(intent);
        return this;
    }

    public final TaskStackBuilder ColorUtils(ComponentName componentName) {
        int size = this.FlutterError.size();
        try {
            Intent intentColorUtilsCompanion = NavUtils.ColorUtilsCompanion(this.ColorUtils, componentName);
            while (intentColorUtilsCompanion != null) {
                this.FlutterError.add(size, intentColorUtilsCompanion);
                intentColorUtilsCompanion = NavUtils.ColorUtilsCompanion(this.ColorUtils, intentColorUtilsCompanion.getComponent());
            }
            return this;
        } catch (PackageManager.NameNotFoundException e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // java.lang.Iterable
    @Deprecated
    public final Iterator<Intent> iterator() {
        return this.FlutterError.iterator();
    }

    public final void FlutterError() {
        if (this.FlutterError.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) this.FlutterError.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        if (ContextCompat.startActivities(this.ColorUtils, intentArr, null)) {
            return;
        }
        Intent intent = new Intent(intentArr[intentArr.length - 1]);
        intent.addFlags(268435456);
        this.ColorUtils.startActivity(intent);
    }
}
