package androidx.work;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class InputMerger {
    private static final String ColorUtils = Logger.ColorUtilsCompanion("InputMerger");

    public abstract Data IsEnabledMessageCompanion(List<Data> list);

    public static InputMerger ColorUtilsCompanion(String str) {
        try {
            return (InputMerger) Class.forName(str).newInstance();
        } catch (Exception e) {
            Logger.FlutterError();
            new Throwable[1][0] = e;
            return null;
        }
    }
}
