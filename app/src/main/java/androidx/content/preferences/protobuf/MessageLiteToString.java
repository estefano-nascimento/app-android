package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.GeneratedMessageLite;
import com.dynatrace.android.agent.Global;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes2.dex */
final class MessageLiteToString {
    MessageLiteToString() {
    }

    static String IsEnabledMessageCompanion(MessageLite messageLite, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(str);
        FlutterError(messageLite, sb, 0);
        return sb.toString();
    }

    private static void FlutterError(MessageLite messageLite, StringBuilder sb, int i) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        TreeSet<String> treeSet = new TreeSet();
        for (Method method : messageLite.getClass().getDeclaredMethods()) {
            map2.put(method.getName(), method);
            if (method.getParameterTypes().length == 0) {
                map.put(method.getName(), method);
                if (method.getName().startsWith("get")) {
                    treeSet.add(method.getName());
                }
            }
        }
        for (String str : treeSet) {
            String strReplaceFirst = str.replaceFirst("get", "");
            if (strReplaceFirst.endsWith("List") && !strReplaceFirst.endsWith("OrBuilderList") && !strReplaceFirst.equals("List")) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(strReplaceFirst.substring(0, 1).toLowerCase());
                sb2.append(strReplaceFirst.substring(1, strReplaceFirst.length() - 4));
                String string = sb2.toString();
                Method method2 = (Method) map.get(str);
                if (method2 != null && method2.getReturnType().equals(List.class)) {
                    IsEnabledMessage(sb, i, IsEnabledMessage(string), GeneratedMessageLite.ColorUtilsCompanion(method2, messageLite, new Object[0]));
                }
            }
            if (strReplaceFirst.endsWith("Map") && !strReplaceFirst.equals("Map")) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(strReplaceFirst.substring(0, 1).toLowerCase());
                sb3.append(strReplaceFirst.substring(1, strReplaceFirst.length() - 3));
                String string2 = sb3.toString();
                Method method3 = (Method) map.get(str);
                if (method3 != null && method3.getReturnType().equals(Map.class) && !method3.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method3.getModifiers())) {
                    IsEnabledMessage(sb, i, IsEnabledMessage(string2), GeneratedMessageLite.ColorUtilsCompanion(method3, messageLite, new Object[0]));
                }
            }
            StringBuilder sb4 = new StringBuilder("set");
            sb4.append(strReplaceFirst);
            if (((Method) map2.get(sb4.toString())) != null) {
                if (strReplaceFirst.endsWith("Bytes")) {
                    StringBuilder sb5 = new StringBuilder("get");
                    sb5.append(strReplaceFirst.substring(0, strReplaceFirst.length() - 5));
                    if (!map.containsKey(sb5.toString())) {
                    }
                }
                StringBuilder sb6 = new StringBuilder();
                sb6.append(strReplaceFirst.substring(0, 1).toLowerCase());
                sb6.append(strReplaceFirst.substring(1));
                String string3 = sb6.toString();
                StringBuilder sb7 = new StringBuilder("get");
                sb7.append(strReplaceFirst);
                Method method4 = (Method) map.get(sb7.toString());
                StringBuilder sb8 = new StringBuilder("has");
                sb8.append(strReplaceFirst);
                Method method5 = (Method) map.get(sb8.toString());
                if (method4 != null) {
                    Object objColorUtilsCompanion = GeneratedMessageLite.ColorUtilsCompanion(method4, messageLite, new Object[0]);
                    if (method5 == null) {
                        if (!FlutterError(objColorUtilsCompanion)) {
                            IsEnabledMessage(sb, i, IsEnabledMessage(string3), objColorUtilsCompanion);
                        }
                    } else if (((Boolean) GeneratedMessageLite.ColorUtilsCompanion(method5, messageLite, new Object[0])).booleanValue()) {
                        IsEnabledMessage(sb, i, IsEnabledMessage(string3), objColorUtilsCompanion);
                    }
                }
            }
        }
        if (messageLite instanceof GeneratedMessageLite.ExtendableMessage) {
            Iterator<Map.Entry<T, Object>> itIsEnabledMessage = ((GeneratedMessageLite.ExtendableMessage) messageLite).extensions.IsEnabledMessage();
            while (itIsEnabledMessage.hasNext()) {
                Map.Entry entry = (Map.Entry) itIsEnabledMessage.next();
                StringBuilder sb9 = new StringBuilder("[");
                sb9.append(((GeneratedMessageLite.ExtensionDescriptor) entry.getKey()).IsEnabledMessage);
                sb9.append("]");
                IsEnabledMessage(sb, i, sb9.toString(), entry.getValue());
            }
        }
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) messageLite;
        if (generatedMessageLite.unknownFields != null) {
            generatedMessageLite.unknownFields.ColorUtils(sb, i);
        }
    }

    private static boolean FlutterError(Object obj) {
        if (obj instanceof Boolean) {
            return !((Boolean) obj).booleanValue();
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue() == 0;
        }
        if (obj instanceof Float) {
            return ((Float) obj).floatValue() == 0.0f;
        }
        if (obj instanceof Double) {
            return ((Double) obj).doubleValue() == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        if (obj instanceof String) {
            return obj.equals("");
        }
        if (obj instanceof ByteString) {
            return obj.equals(ByteString.ColorUtils);
        }
        return obj instanceof MessageLite ? obj == ((MessageLite) obj).WakelockPlusApiCompanionExternalSyntheticLambda1() : (obj instanceof Enum) && ((Enum) obj).ordinal() == 0;
    }

    static final void IsEnabledMessage(StringBuilder sb, int i, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                IsEnabledMessage(sb, i, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                IsEnabledMessage(sb, i, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            sb.append(' ');
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            sb.append(TextFormatEscaper.IsEnabledMessage((String) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof ByteString) {
            sb.append(": \"");
            sb.append(TextFormatEscaper.ColorUtils((ByteString) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof GeneratedMessageLite) {
            sb.append(" {");
            FlutterError((GeneratedMessageLite) obj, sb, i + 2);
            sb.append(Global.NEWLINE);
            while (i2 < i) {
                sb.append(' ');
                i2++;
            }
            sb.append("}");
            return;
        }
        if (obj instanceof Map.Entry) {
            sb.append(" {");
            Map.Entry entry = (Map.Entry) obj;
            int i4 = i + 2;
            IsEnabledMessage(sb, i4, Constants.KEY, entry.getKey());
            IsEnabledMessage(sb, i4, "value", entry.getValue());
            sb.append(Global.NEWLINE);
            while (i2 < i) {
                sb.append(' ');
                i2++;
            }
            sb.append("}");
            return;
        }
        sb.append(": ");
        sb.append(obj.toString());
    }

    private static final String IsEnabledMessage(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (Character.isUpperCase(cCharAt)) {
                sb.append(Global.UNDERSCORE);
            }
            sb.append(Character.toLowerCase(cCharAt));
        }
        return sb.toString();
    }
}
