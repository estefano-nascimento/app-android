package io.flutter.plugins.googlemaps;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.android.gms.maps.model.BitmapDescriptor;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.Tile;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
class Convert {
    Convert() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.google.android.gms.maps.model.BitmapDescriptor toBitmapDescriptor(java.lang.Object r7) {
        /*
            Method dump skipped, instruction units count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.googlemaps.Convert.toBitmapDescriptor(java.lang.Object):com.google.android.gms.maps.model.BitmapDescriptor");
    }

    private static BitmapDescriptor getBitmapFromBytes(List<?> list) {
        if (list.size() == 2) {
            try {
                return BitmapDescriptorFactory.fromBitmap(toBitmap(list.get(1)));
            } catch (Exception e) {
                throw new IllegalArgumentException("Unable to interpret bytes as a valid image.", e);
            }
        }
        StringBuilder sb = new StringBuilder("fromBytes should have exactly one argument, interpretTileOverlayOptions the bytes. Got: ");
        sb.append(list.size());
        throw new IllegalArgumentException(sb.toString());
    }

    private static boolean toBoolean(Object obj) {
        return ((Boolean) obj).booleanValue();
    }

    static CameraPosition toCameraPosition(Object obj) {
        Map<?, ?> map = toMap(obj);
        CameraPosition.Builder builder = CameraPosition.builder();
        builder.bearing(toFloat(map.get("bearing")));
        builder.target(toLatLng(map.get("target")));
        builder.tilt(toFloat(map.get("tilt")));
        builder.zoom(toFloat(map.get("zoom")));
        return builder.build();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static com.google.android.gms.maps.CameraUpdate toCameraUpdate(java.lang.Object r6, float r7) {
        /*
            Method dump skipped, instruction units count: 358
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.googlemaps.Convert.toCameraUpdate(java.lang.Object, float):com.google.android.gms.maps.CameraUpdate");
    }

    private static double toDouble(Object obj) {
        return ((Number) obj).doubleValue();
    }

    private static float toFloat(Object obj) {
        return ((Number) obj).floatValue();
    }

    private static Float toFloatWrapper(Object obj) {
        if (obj == null) {
            return null;
        }
        return Float.valueOf(toFloat(obj));
    }

    private static int toInt(Object obj) {
        return ((Number) obj).intValue();
    }

    static Object cameraPositionToJson(CameraPosition cameraPosition) {
        if (cameraPosition == null) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("bearing", Float.valueOf(cameraPosition.bearing));
        map.put("target", latLngToJson(cameraPosition.target));
        map.put("tilt", Float.valueOf(cameraPosition.tilt));
        map.put("zoom", Float.valueOf(cameraPosition.zoom));
        return map;
    }

    static Object latlngBoundsToJson(LatLngBounds latLngBounds) {
        HashMap map = new HashMap(2);
        map.put("southwest", latLngToJson(latLngBounds.southwest));
        map.put("northeast", latLngToJson(latLngBounds.northeast));
        return map;
    }

    static Object markerIdToJson(String str) {
        if (str == null) {
            return null;
        }
        HashMap map = new HashMap(1);
        map.put("markerId", str);
        return map;
    }

    static Object polygonIdToJson(String str) {
        if (str == null) {
            return null;
        }
        HashMap map = new HashMap(1);
        map.put("polygonId", str);
        return map;
    }

    static Object polylineIdToJson(String str) {
        if (str == null) {
            return null;
        }
        HashMap map = new HashMap(1);
        map.put("polylineId", str);
        return map;
    }

    static Object circleIdToJson(String str) {
        if (str == null) {
            return null;
        }
        HashMap map = new HashMap(1);
        map.put("circleId", str);
        return map;
    }

    static Map<String, Object> tileOverlayArgumentsToJson(String str, int i, int i2, int i3) {
        if (str == null) {
            return null;
        }
        HashMap map = new HashMap(4);
        map.put("tileOverlayId", str);
        map.put("x", Integer.valueOf(i));
        map.put("y", Integer.valueOf(i2));
        map.put("zoom", Integer.valueOf(i3));
        return map;
    }

    static Object latLngToJson(LatLng latLng) {
        return Arrays.asList(Double.valueOf(latLng.latitude), Double.valueOf(latLng.longitude));
    }

    static LatLng toLatLng(Object obj) {
        List<?> list = toList(obj);
        return new LatLng(toDouble(list.get(0)), toDouble(list.get(1)));
    }

    static Point toPoint(Object obj) {
        return new Point(((Integer) toMap(obj).get("x")).intValue(), ((Integer) toMap(obj).get("y")).intValue());
    }

    static Map<String, Integer> pointToJson(Point point) {
        HashMap map = new HashMap(2);
        map.put("x", Integer.valueOf(point.x));
        map.put("y", Integer.valueOf(point.y));
        return map;
    }

    private static LatLngBounds toLatLngBounds(Object obj) {
        if (obj == null) {
            return null;
        }
        List<?> list = toList(obj);
        return new LatLngBounds(toLatLng(list.get(0)), toLatLng(list.get(1)));
    }

    private static List<?> toList(Object obj) {
        return (List) obj;
    }

    private static Map<?, ?> toMap(Object obj) {
        return (Map) obj;
    }

    private static Map<String, Object> toObjectMap(Object obj) {
        HashMap map = new HashMap();
        Map map2 = (Map) obj;
        for (Object obj2 : map2.keySet()) {
            Object obj3 = map2.get(obj2);
            if (obj3 != null) {
                map.put((String) obj2, obj3);
            }
        }
        return map;
    }

    private static float toFractionalPixels(Object obj, float f) {
        return toFloat(obj) * f;
    }

    private static int toPixels(Object obj, float f) {
        return (int) toFractionalPixels(obj, f);
    }

    private static Bitmap toBitmap(Object obj) {
        byte[] bArr = (byte[]) obj;
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        if (bitmapDecodeByteArray != null) {
            return bitmapDecodeByteArray;
        }
        throw new IllegalArgumentException("Unable to decode bytes as a valid bitmap.");
    }

    private static Point toPoint(Object obj, float f) {
        List<?> list = toList(obj);
        return new Point(toPixels(list.get(0), f), toPixels(list.get(1), f));
    }

    private static String toString(Object obj) {
        return (String) obj;
    }

    static void interpretGoogleMapOptions(Object obj, GoogleMapOptionsSink googleMapOptionsSink) {
        Map<?, ?> map = toMap(obj);
        Object obj2 = map.get("cameraTargetBounds");
        if (obj2 != null) {
            googleMapOptionsSink.setCameraTargetBounds(toLatLngBounds(toList(obj2).get(0)));
        }
        Object obj3 = map.get("compassEnabled");
        if (obj3 != null) {
            googleMapOptionsSink.setCompassEnabled(toBoolean(obj3));
        }
        Object obj4 = map.get("mapToolbarEnabled");
        if (obj4 != null) {
            googleMapOptionsSink.setMapToolbarEnabled(toBoolean(obj4));
        }
        Object obj5 = map.get("mapType");
        if (obj5 != null) {
            googleMapOptionsSink.setMapType(toInt(obj5));
        }
        Object obj6 = map.get("minMaxZoomPreference");
        if (obj6 != null) {
            List<?> list = toList(obj6);
            googleMapOptionsSink.setMinMaxZoomPreference(toFloatWrapper(list.get(0)), toFloatWrapper(list.get(1)));
        }
        Object obj7 = map.get("padding");
        if (obj7 != null) {
            List<?> list2 = toList(obj7);
            googleMapOptionsSink.setPadding(toFloat(list2.get(0)), toFloat(list2.get(1)), toFloat(list2.get(2)), toFloat(list2.get(3)));
        }
        Object obj8 = map.get("rotateGesturesEnabled");
        if (obj8 != null) {
            googleMapOptionsSink.setRotateGesturesEnabled(toBoolean(obj8));
        }
        Object obj9 = map.get("scrollGesturesEnabled");
        if (obj9 != null) {
            googleMapOptionsSink.setScrollGesturesEnabled(toBoolean(obj9));
        }
        Object obj10 = map.get("tiltGesturesEnabled");
        if (obj10 != null) {
            googleMapOptionsSink.setTiltGesturesEnabled(toBoolean(obj10));
        }
        Object obj11 = map.get("trackCameraPosition");
        if (obj11 != null) {
            googleMapOptionsSink.setTrackCameraPosition(toBoolean(obj11));
        }
        Object obj12 = map.get("zoomGesturesEnabled");
        if (obj12 != null) {
            googleMapOptionsSink.setZoomGesturesEnabled(toBoolean(obj12));
        }
        Object obj13 = map.get("liteModeEnabled");
        if (obj13 != null) {
            googleMapOptionsSink.setLiteModeEnabled(toBoolean(obj13));
        }
        Object obj14 = map.get("myLocationEnabled");
        if (obj14 != null) {
            googleMapOptionsSink.setMyLocationEnabled(toBoolean(obj14));
        }
        Object obj15 = map.get("zoomControlsEnabled");
        if (obj15 != null) {
            googleMapOptionsSink.setZoomControlsEnabled(toBoolean(obj15));
        }
        Object obj16 = map.get("myLocationButtonEnabled");
        if (obj16 != null) {
            googleMapOptionsSink.setMyLocationButtonEnabled(toBoolean(obj16));
        }
        Object obj17 = map.get("indoorEnabled");
        if (obj17 != null) {
            googleMapOptionsSink.setIndoorEnabled(toBoolean(obj17));
        }
        Object obj18 = map.get("trafficEnabled");
        if (obj18 != null) {
            googleMapOptionsSink.setTrafficEnabled(toBoolean(obj18));
        }
        Object obj19 = map.get("buildingsEnabled");
        if (obj19 != null) {
            googleMapOptionsSink.setBuildingsEnabled(toBoolean(obj19));
        }
    }

    static String interpretMarkerOptions(Object obj, MarkerOptionsSink markerOptionsSink) {
        Map<?, ?> map = toMap(obj);
        Object obj2 = map.get("alpha");
        if (obj2 != null) {
            markerOptionsSink.setAlpha(toFloat(obj2));
        }
        Object obj3 = map.get(LinkHeader.Parameters.Anchor);
        if (obj3 != null) {
            List<?> list = toList(obj3);
            markerOptionsSink.setAnchor(toFloat(list.get(0)), toFloat(list.get(1)));
        }
        Object obj4 = map.get("consumeTapEvents");
        if (obj4 != null) {
            markerOptionsSink.setConsumeTapEvents(toBoolean(obj4));
        }
        Object obj5 = map.get("draggable");
        if (obj5 != null) {
            markerOptionsSink.setDraggable(toBoolean(obj5));
        }
        Object obj6 = map.get("flat");
        if (obj6 != null) {
            markerOptionsSink.setFlat(toBoolean(obj6));
        }
        Object obj7 = map.get("icon");
        if (obj7 != null) {
            markerOptionsSink.setIcon(toBitmapDescriptor(obj7));
        }
        Object obj8 = map.get("infoWindow");
        if (obj8 != null) {
            interpretInfoWindowOptions(markerOptionsSink, toObjectMap(obj8));
        }
        Object obj9 = map.get("position");
        if (obj9 != null) {
            markerOptionsSink.setPosition(toLatLng(obj9));
        }
        Object obj10 = map.get("rotation");
        if (obj10 != null) {
            markerOptionsSink.setRotation(toFloat(obj10));
        }
        Object obj11 = map.get("visible");
        if (obj11 != null) {
            markerOptionsSink.setVisible(toBoolean(obj11));
        }
        Object obj12 = map.get("zIndex");
        if (obj12 != null) {
            markerOptionsSink.setZIndex(toFloat(obj12));
        }
        String str = (String) map.get("markerId");
        if (str != null) {
            return str;
        }
        throw new IllegalArgumentException("markerId was null");
    }

    private static void interpretInfoWindowOptions(MarkerOptionsSink markerOptionsSink, Map<String, Object> map) {
        String str = (String) map.get("title");
        String str2 = (String) map.get("snippet");
        if (str != null) {
            markerOptionsSink.setInfoWindowText(str, str2);
        }
        Object obj = map.get(LinkHeader.Parameters.Anchor);
        if (obj != null) {
            List<?> list = toList(obj);
            markerOptionsSink.setInfoWindowAnchor(toFloat(list.get(0)), toFloat(list.get(1)));
        }
    }

    static String interpretPolygonOptions(Object obj, PolygonOptionsSink polygonOptionsSink) {
        Map<?, ?> map = toMap(obj);
        Object obj2 = map.get("consumeTapEvents");
        if (obj2 != null) {
            polygonOptionsSink.setConsumeTapEvents(toBoolean(obj2));
        }
        Object obj3 = map.get("geodesic");
        if (obj3 != null) {
            polygonOptionsSink.setGeodesic(toBoolean(obj3));
        }
        Object obj4 = map.get("visible");
        if (obj4 != null) {
            polygonOptionsSink.setVisible(toBoolean(obj4));
        }
        Object obj5 = map.get("fillColor");
        if (obj5 != null) {
            polygonOptionsSink.setFillColor(toInt(obj5));
        }
        Object obj6 = map.get("strokeColor");
        if (obj6 != null) {
            polygonOptionsSink.setStrokeColor(toInt(obj6));
        }
        if (map.get("strokeWidth") != null) {
            polygonOptionsSink.setStrokeWidth(toInt(r0));
        }
        Object obj7 = map.get("zIndex");
        if (obj7 != null) {
            polygonOptionsSink.setZIndex(toFloat(obj7));
        }
        Object obj8 = map.get("points");
        if (obj8 != null) {
            polygonOptionsSink.setPoints(toPoints(obj8));
        }
        Object obj9 = map.get("holes");
        if (obj9 != null) {
            polygonOptionsSink.setHoles(toHoles(obj9));
        }
        String str = (String) map.get("polygonId");
        if (str != null) {
            return str;
        }
        throw new IllegalArgumentException("polygonId was null");
    }

    static String interpretPolylineOptions(Object obj, PolylineOptionsSink polylineOptionsSink) {
        Map<?, ?> map = toMap(obj);
        Object obj2 = map.get("consumeTapEvents");
        if (obj2 != null) {
            polylineOptionsSink.setConsumeTapEvents(toBoolean(obj2));
        }
        Object obj3 = map.get(TtmlNode.ATTR_TTS_COLOR);
        if (obj3 != null) {
            polylineOptionsSink.setColor(toInt(obj3));
        }
        Object obj4 = map.get("endCap");
        if (obj4 != null) {
            polylineOptionsSink.setEndCap(toCap(obj4));
        }
        Object obj5 = map.get("geodesic");
        if (obj5 != null) {
            polylineOptionsSink.setGeodesic(toBoolean(obj5));
        }
        Object obj6 = map.get("jointType");
        if (obj6 != null) {
            polylineOptionsSink.setJointType(toInt(obj6));
        }
        Object obj7 = map.get("startCap");
        if (obj7 != null) {
            polylineOptionsSink.setStartCap(toCap(obj7));
        }
        Object obj8 = map.get("visible");
        if (obj8 != null) {
            polylineOptionsSink.setVisible(toBoolean(obj8));
        }
        if (map.get("width") != null) {
            polylineOptionsSink.setWidth(toInt(r0));
        }
        Object obj9 = map.get("zIndex");
        if (obj9 != null) {
            polylineOptionsSink.setZIndex(toFloat(obj9));
        }
        Object obj10 = map.get("points");
        if (obj10 != null) {
            polylineOptionsSink.setPoints(toPoints(obj10));
        }
        Object obj11 = map.get("pattern");
        if (obj11 != null) {
            polylineOptionsSink.setPattern(toPattern(obj11));
        }
        String str = (String) map.get("polylineId");
        if (str != null) {
            return str;
        }
        throw new IllegalArgumentException("polylineId was null");
    }

    static String interpretCircleOptions(Object obj, CircleOptionsSink circleOptionsSink) {
        Map<?, ?> map = toMap(obj);
        Object obj2 = map.get("consumeTapEvents");
        if (obj2 != null) {
            circleOptionsSink.setConsumeTapEvents(toBoolean(obj2));
        }
        Object obj3 = map.get("fillColor");
        if (obj3 != null) {
            circleOptionsSink.setFillColor(toInt(obj3));
        }
        Object obj4 = map.get("strokeColor");
        if (obj4 != null) {
            circleOptionsSink.setStrokeColor(toInt(obj4));
        }
        Object obj5 = map.get("visible");
        if (obj5 != null) {
            circleOptionsSink.setVisible(toBoolean(obj5));
        }
        if (map.get("strokeWidth") != null) {
            circleOptionsSink.setStrokeWidth(toInt(r0));
        }
        Object obj6 = map.get("zIndex");
        if (obj6 != null) {
            circleOptionsSink.setZIndex(toFloat(obj6));
        }
        Object obj7 = map.get(TtmlNode.CENTER);
        if (obj7 != null) {
            circleOptionsSink.setCenter(toLatLng(obj7));
        }
        Object obj8 = map.get("radius");
        if (obj8 != null) {
            circleOptionsSink.setRadius(toDouble(obj8));
        }
        String str = (String) map.get("circleId");
        if (str != null) {
            return str;
        }
        throw new IllegalArgumentException("circleId was null");
    }

    static List<LatLng> toPoints(Object obj) {
        List<?> list = toList(obj);
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<?> it = list.iterator();
        while (it.hasNext()) {
            List<?> list2 = toList(it.next());
            arrayList.add(new LatLng(toDouble(list2.get(0)), toDouble(list2.get(1))));
        }
        return arrayList;
    }

    private static List<List<LatLng>> toHoles(Object obj) {
        List<?> list = toList(obj);
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<?> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(toPoints(it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.util.List<com.google.android.gms.maps.model.PatternItem> toPattern(java.lang.Object r8) {
        /*
            java.util.List r8 = toList(r8)
            boolean r0 = r8.isEmpty()
            if (r0 == 0) goto Lc
            r8 = 0
            return r8
        Lc:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r8.size()
            r0.<init>(r1)
            java.util.Iterator r8 = r8.iterator()
        L19:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto Lb3
            java.lang.Object r1 = r8.next()
            java.util.List r1 = toList(r1)
            r2 = 0
            java.lang.Object r3 = r1.get(r2)
            java.lang.String r3 = toString(r3)
            r3.hashCode()
            int r4 = r3.hashCode()
            r5 = 99657(0x18549, float:1.39649E-40)
            r6 = 2
            r7 = 1
            if (r4 == r5) goto L5d
            r2 = 102102(0x18ed6, float:1.43075E-40)
            if (r4 == r2) goto L53
            r2 = 3075986(0x2eef92, float:4.310374E-39)
            if (r4 == r2) goto L49
            goto L66
        L49:
            java.lang.String r2 = "dash"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L66
            r2 = r6
            goto L67
        L53:
            java.lang.String r2 = "gap"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L66
            r2 = r7
            goto L67
        L5d:
            java.lang.String r4 = "dot"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L66
            goto L67
        L66:
            r2 = -1
        L67:
            if (r2 == 0) goto La9
            if (r2 == r7) goto L97
            if (r2 != r6) goto L7e
            com.google.android.gms.maps.model.Dash r2 = new com.google.android.gms.maps.model.Dash
            java.lang.Object r1 = r1.get(r7)
            float r1 = toFloat(r1)
            r2.<init>(r1)
            r0.add(r2)
            goto L19
        L7e:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot interpret "
            r8.<init>(r1)
            r8.append(r0)
            java.lang.String r0 = " as PatternItem"
            r8.append(r0)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r8 = r8.toString()
            r0.<init>(r8)
            throw r0
        L97:
            com.google.android.gms.maps.model.Gap r2 = new com.google.android.gms.maps.model.Gap
            java.lang.Object r1 = r1.get(r7)
            float r1 = toFloat(r1)
            r2.<init>(r1)
            r0.add(r2)
            goto L19
        La9:
            com.google.android.gms.maps.model.Dot r1 = new com.google.android.gms.maps.model.Dot
            r1.<init>()
            r0.add(r1)
            goto L19
        Lb3:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.googlemaps.Convert.toPattern(java.lang.Object):java.util.List");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.google.android.gms.maps.model.Cap toCap(java.lang.Object r7) {
        /*
            java.util.List r0 = toList(r7)
            r1 = 0
            java.lang.Object r2 = r0.get(r1)
            java.lang.String r2 = toString(r2)
            r2.hashCode()
            int r3 = r2.hashCode()
            r4 = 3
            r5 = 2
            r6 = 1
            switch(r3) {
                case -179356: goto L39;
                case 241309887: goto L2f;
                case 1314340213: goto L25;
                case 1611528865: goto L1b;
                default: goto L1a;
            }
        L1a:
            goto L42
        L1b:
            java.lang.String r1 = "customCap"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L42
            r1 = r4
            goto L43
        L25:
            java.lang.String r1 = "squareCap"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L42
            r1 = r5
            goto L43
        L2f:
            java.lang.String r1 = "buttCap"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L42
            r1 = r6
            goto L43
        L39:
            java.lang.String r3 = "roundCap"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L42
            goto L43
        L42:
            r1 = -1
        L43:
            if (r1 == 0) goto L9a
            if (r1 == r6) goto L94
            if (r1 == r5) goto L8e
            if (r1 != r4) goto L75
            int r7 = r0.size()
            if (r7 != r5) goto L5f
            com.google.android.gms.maps.model.CustomCap r7 = new com.google.android.gms.maps.model.CustomCap
            java.lang.Object r0 = r0.get(r6)
            com.google.android.gms.maps.model.BitmapDescriptor r0 = toBitmapDescriptor(r0)
            r7.<init>(r0)
            return r7
        L5f:
            com.google.android.gms.maps.model.CustomCap r7 = new com.google.android.gms.maps.model.CustomCap
            java.lang.Object r1 = r0.get(r6)
            com.google.android.gms.maps.model.BitmapDescriptor r1 = toBitmapDescriptor(r1)
            java.lang.Object r0 = r0.get(r5)
            float r0 = toFloat(r0)
            r7.<init>(r1, r0)
            return r7
        L75:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot interpret "
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r7 = " as Cap"
            r0.append(r7)
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r7.<init>(r0)
            throw r7
        L8e:
            com.google.android.gms.maps.model.SquareCap r7 = new com.google.android.gms.maps.model.SquareCap
            r7.<init>()
            return r7
        L94:
            com.google.android.gms.maps.model.ButtCap r7 = new com.google.android.gms.maps.model.ButtCap
            r7.<init>()
            return r7
        L9a:
            com.google.android.gms.maps.model.RoundCap r7 = new com.google.android.gms.maps.model.RoundCap
            r7.<init>()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.googlemaps.Convert.toCap(java.lang.Object):com.google.android.gms.maps.model.Cap");
    }

    static String interpretTileOverlayOptions(Map<String, ?> map, TileOverlaySink tileOverlaySink) {
        Object obj = map.get("fadeIn");
        if (obj != null) {
            tileOverlaySink.setFadeIn(toBoolean(obj));
        }
        Object obj2 = map.get("transparency");
        if (obj2 != null) {
            tileOverlaySink.setTransparency(toFloat(obj2));
        }
        Object obj3 = map.get("zIndex");
        if (obj3 != null) {
            tileOverlaySink.setZIndex(toFloat(obj3));
        }
        Object obj4 = map.get("visible");
        if (obj4 != null) {
            tileOverlaySink.setVisible(toBoolean(obj4));
        }
        String str = (String) map.get("tileOverlayId");
        if (str != null) {
            return str;
        }
        throw new IllegalArgumentException("tileOverlayId was null");
    }

    static Tile interpretTile(Map<String, ?> map) {
        return new Tile(toInt(map.get("width")), toInt(map.get("height")), map.get("data") != null ? (byte[]) map.get("data") : null);
    }
}
