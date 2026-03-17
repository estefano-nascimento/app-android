package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.Xml;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
public class KeyFrames {
    static HashMap<String, Constructor<? extends Key>> IsEnabledMessage;
    private HashMap<Integer, ArrayList<Key>> IsEnabledMessageCompanion = new HashMap<>();

    static {
        HashMap<String, Constructor<? extends Key>> map = new HashMap<>();
        IsEnabledMessage = map;
        try {
            map.put("KeyAttribute", KeyAttributes.class.getConstructor(new Class[0]));
            IsEnabledMessage.put("KeyPosition", KeyPosition.class.getConstructor(new Class[0]));
            IsEnabledMessage.put("KeyCycle", KeyCycle.class.getConstructor(new Class[0]));
            IsEnabledMessage.put("KeyTimeCycle", KeyTimeCycle.class.getConstructor(new Class[0]));
            IsEnabledMessage.put("KeyTrigger", KeyTrigger.class.getConstructor(new Class[0]));
        } catch (NoSuchMethodException unused) {
        }
    }

    public KeyFrames(Context context, XmlPullParser xmlPullParser) {
        try {
            int eventType = xmlPullParser.getEventType();
            Key key = null;
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    if (IsEnabledMessage.containsKey(name)) {
                        try {
                            Key keyNewInstance = IsEnabledMessage.get(name).newInstance(new Object[0]);
                            try {
                                keyNewInstance.ColorUtils(context, Xml.asAttributeSet(xmlPullParser));
                                if (!this.IsEnabledMessageCompanion.containsKey(Integer.valueOf(keyNewInstance.IsEnabledMessageCompanion))) {
                                    this.IsEnabledMessageCompanion.put(Integer.valueOf(keyNewInstance.IsEnabledMessageCompanion), new ArrayList<>());
                                }
                                this.IsEnabledMessageCompanion.get(Integer.valueOf(keyNewInstance.IsEnabledMessageCompanion)).add(keyNewInstance);
                            } catch (Exception unused) {
                            }
                            key = keyNewInstance;
                        } catch (Exception unused2) {
                        }
                    } else if (name.equalsIgnoreCase("CustomAttribute") && key != null && key.ColorUtilsCompanion != null) {
                        ConstraintAttribute.ColorUtils(context, xmlPullParser, key.ColorUtilsCompanion);
                    }
                } else if (eventType == 3 && "KeyFrameSet".equals(xmlPullParser.getName())) {
                    return;
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
    }

    public final void ColorUtils(MotionController motionController) {
        ArrayList<Key> arrayList = this.IsEnabledMessageCompanion.get(Integer.valueOf(motionController.Messages_gKt));
        if (arrayList != null) {
            motionController.WakelockPlusApi.addAll(arrayList);
        }
        ArrayList<Key> arrayList2 = this.IsEnabledMessageCompanion.get(-1);
        if (arrayList2 != null) {
            for (Key key : arrayList2) {
                String str = ((ConstraintLayout.LayoutParams) motionController._CREATION.getLayoutParams()).WakelockPlusApiCompanion;
                String str2 = key.FlutterError;
                if (str2 != null && str != null && str.matches(str2)) {
                    motionController.WakelockPlusApi.add(key);
                }
            }
        }
    }
}
