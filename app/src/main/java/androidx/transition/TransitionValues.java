package androidx.transition;

import android.view.View;
import com.dynatrace.android.agent.Global;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class TransitionValues {
    public View ColorUtils;
    public final Map<String, Object> IsEnabledMessageCompanion = new HashMap();
    final ArrayList<Transition> FlutterError = new ArrayList<>();

    @Deprecated
    public TransitionValues() {
    }

    public TransitionValues(View view) {
        this.ColorUtils = view;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof TransitionValues)) {
            return false;
        }
        TransitionValues transitionValues = (TransitionValues) obj;
        return this.ColorUtils == transitionValues.ColorUtils && this.IsEnabledMessageCompanion.equals(transitionValues.IsEnabledMessageCompanion);
    }

    public int hashCode() {
        return (this.ColorUtils.hashCode() * 31) + this.IsEnabledMessageCompanion.hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("TransitionValues@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(":\n");
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(string);
        sb2.append("    view = ");
        sb2.append(this.ColorUtils);
        sb2.append(Global.NEWLINE);
        String string2 = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(string2);
        sb3.append("    values:");
        String string3 = sb3.toString();
        for (String str : this.IsEnabledMessageCompanion.keySet()) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(string3);
            sb4.append("    ");
            sb4.append(str);
            sb4.append(": ");
            sb4.append(this.IsEnabledMessageCompanion.get(str));
            sb4.append(Global.NEWLINE);
            string3 = sb4.toString();
        }
        return string3;
    }
}
