package androidx.core.content.res;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Base64;
import android.util.Xml;
import androidx.core.R;
import androidx.core.provider.FontRequest;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
public class FontResourcesParserCompat {

    public interface FamilyResourceEntry {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface FetchStrategy {
    }

    public static final class ProviderResourceEntry implements FamilyResourceEntry {
        private final String ColorUtils;
        private final int ColorUtilsCompanion;
        private final int FlutterError;
        private final FontRequest IsEnabledMessageCompanion;

        public ProviderResourceEntry(FontRequest fontRequest, int i, int i2, String str) {
            this.IsEnabledMessageCompanion = fontRequest;
            this.ColorUtilsCompanion = i;
            this.FlutterError = i2;
            this.ColorUtils = str;
        }

        public final int ColorUtilsCompanion() {
            return this.FlutterError;
        }

        public final String ColorUtils() {
            return this.ColorUtils;
        }

        public final FontRequest IsEnabledMessage() {
            return this.IsEnabledMessageCompanion;
        }

        public final int FlutterError() {
            return this.ColorUtilsCompanion;
        }
    }

    public static final class FontFileResourceEntry {
        private final String ColorUtils;
        private final int ColorUtilsCompanion;
        private final String FlutterError;
        private final boolean IsEnabledMessage;
        private final int IsEnabledMessageCompanion;
        private final int ToggleMessage;

        public FontFileResourceEntry(String str, int i, boolean z, String str2, int i2, int i3) {
            this.ColorUtils = str;
            this.ToggleMessage = i;
            this.IsEnabledMessage = z;
            this.FlutterError = str2;
            this.IsEnabledMessageCompanion = i2;
            this.ColorUtilsCompanion = i3;
        }

        public final boolean ToggleMessageCompanion() {
            return this.IsEnabledMessage;
        }

        public final int ColorUtils() {
            return this.ToggleMessage;
        }

        public final String ColorUtilsCompanion() {
            return this.FlutterError;
        }

        public final int FlutterError() {
            return this.IsEnabledMessageCompanion;
        }

        public final int IsEnabledMessageCompanion() {
            return this.ColorUtilsCompanion;
        }

        public final String IsEnabledMessage() {
            return this.ColorUtils;
        }
    }

    public static final class FontFamilyFilesResourceEntry implements FamilyResourceEntry {
        private final FontFileResourceEntry[] ColorUtilsCompanion;

        public FontFamilyFilesResourceEntry(FontFileResourceEntry[] fontFileResourceEntryArr) {
            this.ColorUtilsCompanion = fontFileResourceEntryArr;
        }

        public final FontFileResourceEntry[] ColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }
    }

    public static FamilyResourceEntry ColorUtils(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        return ColorUtilsCompanion(xmlPullParser, resources);
    }

    private static FamilyResourceEntry ColorUtilsCompanion(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return IsEnabledMessage(xmlPullParser, resources);
        }
        ColorUtilsCompanion(xmlPullParser);
        return null;
    }

    private static FamilyResourceEntry IsEnabledMessage(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.ToggleMessageCompanion);
        String string = typedArrayObtainAttributes.getString(R.styleable.ICustomTabsCallbackDefault);
        String string2 = typedArrayObtainAttributes.getString(R.styleable.ICustomTabsCallbackStub);
        String string3 = typedArrayObtainAttributes.getString(R.styleable.ICustomTabsCallback_Parcel);
        int resourceId = typedArrayObtainAttributes.getResourceId(R.styleable.ICustomTabsServiceDefault, 0);
        int integer = typedArrayObtainAttributes.getInteger(R.styleable.ICustomTabsCallbackStubProxy, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(R.styleable.ICustomTabsService, 500);
        String string4 = typedArrayObtainAttributes.getString(R.styleable.ICustomTabsService_Parcel);
        typedArrayObtainAttributes.recycle();
        if (string != null && string2 != null && string3 != null) {
            while (xmlPullParser.next() != 3) {
                ColorUtilsCompanion(xmlPullParser);
            }
            return new ProviderResourceEntry(new FontRequest(string, string2, string3, IsEnabledMessage(resources, resourceId)), integer, integer2, string4);
        }
        ArrayList arrayList = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("font")) {
                    arrayList.add(IsEnabledMessageCompanion(xmlPullParser, resources));
                } else {
                    ColorUtilsCompanion(xmlPullParser);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new FontFamilyFilesResourceEntry((FontFileResourceEntry[]) arrayList.toArray(new FontFileResourceEntry[0]));
    }

    private static int ColorUtils(TypedArray typedArray, int i) {
        return Api21Impl.IsEnabledMessageCompanion(typedArray, i);
    }

    public static List<List<byte[]>> IsEnabledMessage(Resources resources, int i) {
        if (i == 0) {
            return Collections.emptyList();
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (ColorUtils(typedArrayObtainTypedArray, 0) == 1) {
                for (int i2 = 0; i2 < typedArrayObtainTypedArray.length(); i2++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i2, 0);
                    if (resourceId != 0) {
                        arrayList.add(IsEnabledMessageCompanion(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(IsEnabledMessageCompanion(resources.getStringArray(i)));
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    private static List<byte[]> IsEnabledMessageCompanion(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }

    private static FontFileResourceEntry IsEnabledMessageCompanion(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.ToggleMessage);
        if (typedArrayObtainAttributes.hasValue(R.styleable._CREATION)) {
            i = R.styleable._CREATION;
        } else {
            i = R.styleable.ArtificialStackFrames;
        }
        int i6 = typedArrayObtainAttributes.getInt(i, 400);
        if (typedArrayObtainAttributes.hasValue(R.styleable.ICustomTabsCallback)) {
            i2 = R.styleable.ICustomTabsCallback;
        } else {
            i2 = R.styleable.WakelockPlusApiCompanioncodec2;
        }
        boolean z = 1 == typedArrayObtainAttributes.getInt(i2, 0);
        if (typedArrayObtainAttributes.hasValue(R.styleable.CoroutineDebuggingKt)) {
            i3 = R.styleable.CoroutineDebuggingKt;
        } else {
            i3 = R.styleable.WakelockPlusApiCompanionExternalSyntheticLambda0;
        }
        if (typedArrayObtainAttributes.hasValue(R.styleable._BOUNDARY)) {
            i4 = R.styleable._BOUNDARY;
        } else {
            i4 = R.styleable.WakelockPlusApiCodec;
        }
        String string = typedArrayObtainAttributes.getString(i4);
        int i7 = typedArrayObtainAttributes.getInt(i3, 0);
        if (typedArrayObtainAttributes.hasValue(R.styleable.WakelockPlusApiCompanionExternalSyntheticLambda1)) {
            i5 = R.styleable.WakelockPlusApiCompanionExternalSyntheticLambda1;
        } else {
            i5 = R.styleable.Messages_gKt;
        }
        int resourceId = typedArrayObtainAttributes.getResourceId(i5, 0);
        String string2 = typedArrayObtainAttributes.getString(i5);
        typedArrayObtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            ColorUtilsCompanion(xmlPullParser);
        }
        return new FontFileResourceEntry(string2, i6, z, string, i7, resourceId);
    }

    private static void ColorUtilsCompanion(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i = 1;
        while (i > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i++;
            } else if (next == 3) {
                i--;
            }
        }
    }

    private FontResourcesParserCompat() {
    }

    static class Api21Impl {
        private Api21Impl() {
        }

        static int IsEnabledMessageCompanion(TypedArray typedArray, int i) {
            return typedArray.getType(i);
        }
    }
}
