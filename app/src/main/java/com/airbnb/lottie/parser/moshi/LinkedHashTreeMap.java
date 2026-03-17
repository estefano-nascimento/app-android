package com.airbnb.lottie.parser.moshi;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
final class LinkedHashTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {
    private static final Comparator<Comparable> ToggleMessageCompanion = new Comparator<Comparable>() { // from class: com.airbnb.lottie.parser.moshi.LinkedHashTreeMap.1
        @Override // java.util.Comparator
        public final /* synthetic */ int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    };
    int ColorUtils;
    Comparator<? super K> ColorUtilsCompanion;
    final Node<K, V> FlutterError;
    int IsEnabledMessage;
    Node<K, V>[] IsEnabledMessageCompanion;
    private LinkedHashTreeMap<K, V>.EntrySet Messages_gKt;
    private LinkedHashTreeMap<K, V>.KeySet WakelockPlusApi;
    int WakelockPlusApiCompanion;

    LinkedHashTreeMap() {
        this((byte) 0);
    }

    private LinkedHashTreeMap(byte b) {
        this.ColorUtils = 0;
        this.IsEnabledMessage = 0;
        this.ColorUtilsCompanion = ToggleMessageCompanion;
        this.FlutterError = new Node<>();
        this.IsEnabledMessageCompanion = new Node[16];
        int i = 16 / 2;
        int i2 = 16 / 4;
        this.WakelockPlusApiCompanion = 12;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        Node<K, V> nodeFlutterError = FlutterError(obj);
        if (nodeFlutterError != null) {
            return nodeFlutterError.Messages_gKt;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return FlutterError(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V put(K k, V v) {
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        Node<K, V> nodeColorUtilsCompanion = ColorUtilsCompanion(k, true);
        V v2 = nodeColorUtilsCompanion.Messages_gKt;
        nodeColorUtilsCompanion.Messages_gKt = v;
        return v2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        Arrays.fill(this.IsEnabledMessageCompanion, (Object) null);
        this.ColorUtils = 0;
        this.IsEnabledMessage++;
        Node<K, V> node = this.FlutterError;
        Node<K, V> node2 = node.IsEnabledMessage;
        while (node2 != node) {
            Node<K, V> node3 = node2.IsEnabledMessage;
            node2.ToggleMessageCompanion = null;
            node2.IsEnabledMessage = null;
            node2 = node3;
        }
        node.ToggleMessageCompanion = node;
        node.IsEnabledMessage = node;
    }

    private Node<K, V> ColorUtilsCompanion(K k, boolean z) {
        Node<K, V> node;
        int i;
        Node<K, V> node2;
        Node<K, V> node3;
        Node<K, V> node4;
        int iCompare;
        Comparator<? super K> comparator = this.ColorUtilsCompanion;
        Node<K, V>[] nodeArr = this.IsEnabledMessageCompanion;
        int iHashCode = k.hashCode();
        int i2 = iHashCode ^ ((iHashCode >>> 20) ^ (iHashCode >>> 12));
        int i3 = (i2 >>> 4) ^ (i2 ^ (i2 >>> 7));
        int i4 = 1;
        int length = (nodeArr.length - 1) & i3;
        Node<K, V> node5 = nodeArr[length];
        Node<K, V> node6 = null;
        if (node5 != null) {
            Comparable comparable = comparator == ToggleMessageCompanion ? (Comparable) k : null;
            while (true) {
                if (comparable != null) {
                    iCompare = comparable.compareTo(node5.ColorUtils);
                } else {
                    iCompare = comparator.compare(k, node5.ColorUtils);
                }
                if (iCompare == 0) {
                    return node5;
                }
                Node<K, V> node7 = iCompare < 0 ? node5.FlutterError : node5.WakelockPlusApiCompanion;
                if (node7 == null) {
                    node = node5;
                    i = iCompare;
                    break;
                }
                node5 = node7;
            }
        } else {
            node = node5;
            i = 0;
        }
        if (!z) {
            return null;
        }
        Node<K, V> node8 = this.FlutterError;
        if (node == null) {
            if (comparator == ToggleMessageCompanion && !(k instanceof Comparable)) {
                StringBuilder sb = new StringBuilder();
                sb.append(k.getClass().getName());
                sb.append(" is not Comparable");
                throw new ClassCastException(sb.toString());
            }
            node2 = new Node<>(node, k, i3, node8, node8.ToggleMessageCompanion);
            nodeArr[length] = node2;
        } else {
            Node<K, V> node9 = new Node<>(node, k, i3, node8, node8.ToggleMessageCompanion);
            if (i < 0) {
                node.FlutterError = node9;
            } else {
                node.WakelockPlusApiCompanion = node9;
            }
            ColorUtils(node, true);
            node2 = node9;
        }
        int i5 = this.ColorUtils;
        this.ColorUtils = i5 + 1;
        if (i5 > this.WakelockPlusApiCompanion) {
            Node<K, V>[] nodeArr2 = this.IsEnabledMessageCompanion;
            int length2 = nodeArr2.length;
            int i6 = length2 * 2;
            Node<K, V>[] nodeArr3 = new Node[i6];
            AvlIterator avlIterator = new AvlIterator();
            AvlBuilder avlBuilder = new AvlBuilder();
            AvlBuilder avlBuilder2 = new AvlBuilder();
            int i7 = 0;
            while (i7 < length2) {
                Node<K, V> node10 = nodeArr2[i7];
                if (node10 != null) {
                    Node<K, V> node11 = node6;
                    for (Node<K, V> node12 = node10; node12 != null; node12 = node12.FlutterError) {
                        node12.WakelockPlusApi = node11;
                        node11 = node12;
                    }
                    avlIterator.IsEnabledMessage = node11;
                    int i8 = 0;
                    int i9 = 0;
                    while (true) {
                        Node<K, V> nodeColorUtils = avlIterator.ColorUtils();
                        if (nodeColorUtils == null) {
                            break;
                        }
                        if ((nodeColorUtils.IsEnabledMessageCompanion & length2) == 0) {
                            i8++;
                        } else {
                            i9++;
                        }
                    }
                    avlBuilder.ColorUtilsCompanion = ((Integer.highestOneBit(i8) * 2) - i4) - i8;
                    avlBuilder.IsEnabledMessageCompanion = 0;
                    avlBuilder.ColorUtils = 0;
                    node6 = null;
                    avlBuilder.IsEnabledMessage = null;
                    avlBuilder2.ColorUtilsCompanion = ((Integer.highestOneBit(i9) * 2) - 1) - i9;
                    avlBuilder2.IsEnabledMessageCompanion = 0;
                    avlBuilder2.ColorUtils = 0;
                    avlBuilder2.IsEnabledMessage = null;
                    Node<K, V> node13 = null;
                    while (node10 != null) {
                        node10.WakelockPlusApi = node13;
                        Node<K, V> node14 = node10;
                        node10 = node10.FlutterError;
                        node13 = node14;
                    }
                    avlIterator.IsEnabledMessage = node13;
                    while (true) {
                        Node<K, V> nodeColorUtils2 = avlIterator.ColorUtils();
                        if (nodeColorUtils2 == null) {
                            break;
                        }
                        if ((nodeColorUtils2.IsEnabledMessageCompanion & length2) == 0) {
                            avlBuilder.ColorUtils(nodeColorUtils2);
                        } else {
                            avlBuilder2.ColorUtils(nodeColorUtils2);
                        }
                    }
                    if (i8 > 0) {
                        node3 = avlBuilder.IsEnabledMessage;
                        if (node3.WakelockPlusApi != null) {
                            throw new IllegalStateException();
                        }
                    } else {
                        node3 = null;
                    }
                    nodeArr3[i7] = node3;
                    if (i9 > 0) {
                        node4 = avlBuilder2.IsEnabledMessage;
                        if (node4.WakelockPlusApi != null) {
                            throw new IllegalStateException();
                        }
                    } else {
                        node4 = null;
                    }
                    nodeArr3[i7 + length2] = node4;
                }
                i7++;
                i4 = 1;
            }
            this.IsEnabledMessageCompanion = nodeArr3;
            this.WakelockPlusApiCompanion = (i6 / 2) + (i6 / 4);
        }
        this.IsEnabledMessage++;
        return node2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    final Node<K, V> FlutterError(Object obj) {
        if (obj == 0) {
            return null;
        }
        try {
            return ColorUtilsCompanion(obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    final Node<K, V> ColorUtils(Map.Entry<?, ?> entry) {
        Node<K, V> nodeFlutterError = FlutterError(entry.getKey());
        if (nodeFlutterError != null) {
            V v = nodeFlutterError.Messages_gKt;
            Object value = entry.getValue();
            if (v == value) {
                return nodeFlutterError;
            }
            if (v != null && v.equals(value)) {
                return nodeFlutterError;
            }
        }
        return null;
    }

    final void FlutterError(Node<K, V> node, boolean z) {
        Node<K, V> node2;
        Node<K, V> node3;
        int i;
        if (z) {
            node.ToggleMessageCompanion.IsEnabledMessage = node.IsEnabledMessage;
            node.IsEnabledMessage.ToggleMessageCompanion = node.ToggleMessageCompanion;
            node.ToggleMessageCompanion = null;
            node.IsEnabledMessage = null;
        }
        Node<K, V> node4 = node.FlutterError;
        Node<K, V> node5 = node.WakelockPlusApiCompanion;
        Node<K, V> node6 = node.WakelockPlusApi;
        int i2 = 0;
        if (node4 != null && node5 != null) {
            if (node4.ColorUtilsCompanion > node5.ColorUtilsCompanion) {
                Node<K, V> node7 = node4.WakelockPlusApiCompanion;
                while (true) {
                    Node<K, V> node8 = node7;
                    node3 = node4;
                    node4 = node8;
                    if (node4 == null) {
                        break;
                    } else {
                        node7 = node4.WakelockPlusApiCompanion;
                    }
                }
            } else {
                Node<K, V> node9 = node5.FlutterError;
                while (true) {
                    node2 = node5;
                    node5 = node9;
                    if (node5 == null) {
                        break;
                    } else {
                        node9 = node5.FlutterError;
                    }
                }
                node3 = node2;
            }
            FlutterError(node3, false);
            Node<K, V> node10 = node.FlutterError;
            if (node10 != null) {
                i = node10.ColorUtilsCompanion;
                node3.FlutterError = node10;
                node10.WakelockPlusApi = node3;
                node.FlutterError = null;
            } else {
                i = 0;
            }
            Node<K, V> node11 = node.WakelockPlusApiCompanion;
            if (node11 != null) {
                i2 = node11.ColorUtilsCompanion;
                node3.WakelockPlusApiCompanion = node11;
                node11.WakelockPlusApi = node3;
                node.WakelockPlusApiCompanion = null;
            }
            node3.ColorUtilsCompanion = Math.max(i, i2) + 1;
            IsEnabledMessageCompanion(node, node3);
            return;
        }
        if (node4 != null) {
            IsEnabledMessageCompanion(node, node4);
            node.FlutterError = null;
        } else if (node5 != null) {
            IsEnabledMessageCompanion(node, node5);
            node.WakelockPlusApiCompanion = null;
        } else {
            IsEnabledMessageCompanion(node, null);
        }
        ColorUtils(node6, false);
        this.ColorUtils--;
        this.IsEnabledMessage++;
    }

    private void IsEnabledMessageCompanion(Node<K, V> node, Node<K, V> node2) {
        Node<K, V> node3 = node.WakelockPlusApi;
        node.WakelockPlusApi = null;
        if (node2 != null) {
            node2.WakelockPlusApi = node3;
        }
        if (node3 != null) {
            if (node3.FlutterError == node) {
                node3.FlutterError = node2;
                return;
            } else {
                node3.WakelockPlusApiCompanion = node2;
                return;
            }
        }
        int i = node.IsEnabledMessageCompanion;
        this.IsEnabledMessageCompanion[i & (r0.length - 1)] = node2;
    }

    private void ColorUtils(Node<K, V> node, boolean z) {
        while (node != null) {
            Node<K, V> node2 = node.FlutterError;
            Node<K, V> node3 = node.WakelockPlusApiCompanion;
            int i = node2 != null ? node2.ColorUtilsCompanion : 0;
            int i2 = node3 != null ? node3.ColorUtilsCompanion : 0;
            int i3 = i - i2;
            if (i3 == -2) {
                Node<K, V> node4 = node3.FlutterError;
                Node<K, V> node5 = node3.WakelockPlusApiCompanion;
                int i4 = (node4 != null ? node4.ColorUtilsCompanion : 0) - (node5 != null ? node5.ColorUtilsCompanion : 0);
                if (i4 != -1 && (i4 != 0 || z)) {
                    IsEnabledMessage(node3);
                }
                ColorUtils((Node) node);
                if (z) {
                    return;
                }
            } else if (i3 == 2) {
                Node<K, V> node6 = node2.FlutterError;
                Node<K, V> node7 = node2.WakelockPlusApiCompanion;
                int i5 = (node6 != null ? node6.ColorUtilsCompanion : 0) - (node7 != null ? node7.ColorUtilsCompanion : 0);
                if (i5 != 1 && (i5 != 0 || z)) {
                    ColorUtils((Node) node2);
                }
                IsEnabledMessage(node);
                if (z) {
                    return;
                }
            } else if (i3 == 0) {
                node.ColorUtilsCompanion = i + 1;
                if (z) {
                    return;
                }
            } else {
                node.ColorUtilsCompanion = Math.max(i, i2) + 1;
                if (!z) {
                    return;
                }
            }
            node = node.WakelockPlusApi;
        }
    }

    private void ColorUtils(Node<K, V> node) {
        Node<K, V> node2 = node.FlutterError;
        Node<K, V> node3 = node.WakelockPlusApiCompanion;
        Node<K, V> node4 = node3.FlutterError;
        Node<K, V> node5 = node3.WakelockPlusApiCompanion;
        node.WakelockPlusApiCompanion = node4;
        if (node4 != null) {
            node4.WakelockPlusApi = node;
        }
        IsEnabledMessageCompanion(node, node3);
        node3.FlutterError = node;
        node.WakelockPlusApi = node3;
        node.ColorUtilsCompanion = Math.max(node2 != null ? node2.ColorUtilsCompanion : 0, node4 != null ? node4.ColorUtilsCompanion : 0) + 1;
        node3.ColorUtilsCompanion = Math.max(node.ColorUtilsCompanion, node5 != null ? node5.ColorUtilsCompanion : 0) + 1;
    }

    private void IsEnabledMessage(Node<K, V> node) {
        Node<K, V> node2 = node.FlutterError;
        Node<K, V> node3 = node.WakelockPlusApiCompanion;
        Node<K, V> node4 = node2.FlutterError;
        Node<K, V> node5 = node2.WakelockPlusApiCompanion;
        node.FlutterError = node5;
        if (node5 != null) {
            node5.WakelockPlusApi = node;
        }
        IsEnabledMessageCompanion(node, node2);
        node2.WakelockPlusApiCompanion = node;
        node.WakelockPlusApi = node2;
        node.ColorUtilsCompanion = Math.max(node3 != null ? node3.ColorUtilsCompanion : 0, node5 != null ? node5.ColorUtilsCompanion : 0) + 1;
        node2.ColorUtilsCompanion = Math.max(node.ColorUtilsCompanion, node4 != null ? node4.ColorUtilsCompanion : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        LinkedHashTreeMap<K, V>.EntrySet entrySet = this.Messages_gKt;
        if (entrySet != null) {
            return entrySet;
        }
        LinkedHashTreeMap<K, V>.EntrySet entrySet2 = new EntrySet();
        this.Messages_gKt = entrySet2;
        return entrySet2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<K> keySet() {
        LinkedHashTreeMap<K, V>.KeySet keySet = this.WakelockPlusApi;
        if (keySet != null) {
            return keySet;
        }
        LinkedHashTreeMap<K, V>.KeySet keySet2 = new KeySet();
        this.WakelockPlusApi = keySet2;
        return keySet2;
    }

    static final class Node<K, V> implements Map.Entry<K, V> {
        final K ColorUtils;
        int ColorUtilsCompanion;
        Node<K, V> FlutterError;
        Node<K, V> IsEnabledMessage;
        final int IsEnabledMessageCompanion;
        V Messages_gKt;
        Node<K, V> ToggleMessageCompanion;
        Node<K, V> WakelockPlusApi;
        Node<K, V> WakelockPlusApiCompanion;

        Node() {
            this.ColorUtils = null;
            this.IsEnabledMessageCompanion = -1;
            this.ToggleMessageCompanion = this;
            this.IsEnabledMessage = this;
        }

        Node(Node<K, V> node, K k, int i, Node<K, V> node2, Node<K, V> node3) {
            this.WakelockPlusApi = node;
            this.ColorUtils = k;
            this.IsEnabledMessageCompanion = i;
            this.ColorUtilsCompanion = 1;
            this.IsEnabledMessage = node2;
            this.ToggleMessageCompanion = node3;
            node3.IsEnabledMessage = this;
            node2.ToggleMessageCompanion = this;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            K k = this.ColorUtils;
            if (k == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!k.equals(entry.getKey())) {
                return false;
            }
            V v = this.Messages_gKt;
            if (v == null) {
                if (entry.getValue() != null) {
                    return false;
                }
            } else if (!v.equals(entry.getValue())) {
                return false;
            }
            return true;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            K k = this.ColorUtils;
            int iHashCode = k == null ? 0 : k.hashCode();
            V v = this.Messages_gKt;
            return iHashCode ^ (v != null ? v.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.ColorUtils);
            sb.append("=");
            sb.append(this.Messages_gKt);
            return sb.toString();
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v) {
            V v2 = this.Messages_gKt;
            this.Messages_gKt = v;
            return v2;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.Messages_gKt;
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.ColorUtils;
        }
    }

    static class AvlIterator<K, V> {
        Node<K, V> IsEnabledMessage;

        AvlIterator() {
        }

        public final Node<K, V> ColorUtils() {
            Node<K, V> node = this.IsEnabledMessage;
            if (node == null) {
                return null;
            }
            Node<K, V> node2 = node.WakelockPlusApi;
            node.WakelockPlusApi = null;
            for (Node<K, V> node3 = node.WakelockPlusApiCompanion; node3 != null; node3 = node3.FlutterError) {
                node3.WakelockPlusApi = node2;
                node2 = node3;
            }
            this.IsEnabledMessage = node2;
            return node;
        }
    }

    static final class AvlBuilder<K, V> {
        int ColorUtils;
        int ColorUtilsCompanion;
        Node<K, V> IsEnabledMessage;
        int IsEnabledMessageCompanion;

        AvlBuilder() {
        }

        final void ColorUtils(Node<K, V> node) {
            node.WakelockPlusApiCompanion = null;
            node.WakelockPlusApi = null;
            node.FlutterError = null;
            node.ColorUtilsCompanion = 1;
            int i = this.ColorUtilsCompanion;
            if (i > 0) {
                int i2 = this.IsEnabledMessageCompanion;
                if ((i2 & 1) == 0) {
                    this.IsEnabledMessageCompanion = i2 + 1;
                    this.ColorUtilsCompanion = i - 1;
                    this.ColorUtils++;
                }
            }
            node.WakelockPlusApi = this.IsEnabledMessage;
            this.IsEnabledMessage = node;
            int i3 = this.IsEnabledMessageCompanion;
            int i4 = i3 + 1;
            this.IsEnabledMessageCompanion = i4;
            int i5 = this.ColorUtilsCompanion;
            if (i5 > 0 && (i4 & 1) == 0) {
                this.IsEnabledMessageCompanion = i3 + 2;
                this.ColorUtilsCompanion = i5 - 1;
                this.ColorUtils++;
            }
            int i6 = 4;
            while (true) {
                int i7 = i6 - 1;
                if ((this.IsEnabledMessageCompanion & i7) != i7) {
                    return;
                }
                int i8 = this.ColorUtils;
                if (i8 == 0) {
                    Node<K, V> node2 = this.IsEnabledMessage;
                    Node<K, V> node3 = node2.WakelockPlusApi;
                    Node<K, V> node4 = node3.WakelockPlusApi;
                    node3.WakelockPlusApi = node4.WakelockPlusApi;
                    this.IsEnabledMessage = node3;
                    node3.FlutterError = node4;
                    node3.WakelockPlusApiCompanion = node2;
                    node3.ColorUtilsCompanion = node2.ColorUtilsCompanion + 1;
                    node4.WakelockPlusApi = node3;
                    node2.WakelockPlusApi = node3;
                } else {
                    if (i8 == 1) {
                        Node<K, V> node5 = this.IsEnabledMessage;
                        Node<K, V> node6 = node5.WakelockPlusApi;
                        this.IsEnabledMessage = node6;
                        node6.WakelockPlusApiCompanion = node5;
                        node6.ColorUtilsCompanion = node5.ColorUtilsCompanion + 1;
                        node5.WakelockPlusApi = node6;
                    } else if (i8 == 2) {
                    }
                    this.ColorUtils = 0;
                }
                i6 *= 2;
            }
        }
    }

    abstract class LinkedTreeMapIterator<T> implements Iterator<T> {
        Node<K, V> ColorUtilsCompanion = null;
        Node<K, V> IsEnabledMessage;
        int IsEnabledMessageCompanion;

        LinkedTreeMapIterator() {
            this.IsEnabledMessage = LinkedHashTreeMap.this.FlutterError.IsEnabledMessage;
            this.IsEnabledMessageCompanion = LinkedHashTreeMap.this.IsEnabledMessage;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.IsEnabledMessage != LinkedHashTreeMap.this.FlutterError;
        }

        final Node<K, V> IsEnabledMessageCompanion() {
            Node<K, V> node = this.IsEnabledMessage;
            if (node == LinkedHashTreeMap.this.FlutterError) {
                throw new NoSuchElementException();
            }
            if (LinkedHashTreeMap.this.IsEnabledMessage != this.IsEnabledMessageCompanion) {
                throw new ConcurrentModificationException();
            }
            this.IsEnabledMessage = node.IsEnabledMessage;
            this.ColorUtilsCompanion = node;
            return node;
        }

        @Override // java.util.Iterator
        public final void remove() {
            Node<K, V> node = this.ColorUtilsCompanion;
            if (node == null) {
                throw new IllegalStateException();
            }
            LinkedHashTreeMap.this.FlutterError(node, true);
            this.ColorUtilsCompanion = null;
            this.IsEnabledMessageCompanion = LinkedHashTreeMap.this.IsEnabledMessage;
        }
    }

    final class EntrySet extends AbstractSet<Map.Entry<K, V>> {
        EntrySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return LinkedHashTreeMap.this.ColorUtils;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new LinkedHashTreeMap<K, V>.LinkedTreeMapIterator<Map.Entry<K, V>>() { // from class: com.airbnb.lottie.parser.moshi.LinkedHashTreeMap.EntrySet.1
                {
                    LinkedHashTreeMap linkedHashTreeMap = LinkedHashTreeMap.this;
                }

                @Override // java.util.Iterator
                public /* synthetic */ Object next() {
                    return IsEnabledMessageCompanion();
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && LinkedHashTreeMap.this.ColorUtils((Map.Entry<?, ?>) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            Node<K, V> nodeColorUtils;
            if (!(obj instanceof Map.Entry) || (nodeColorUtils = LinkedHashTreeMap.this.ColorUtils((Map.Entry<?, ?>) obj)) == null) {
                return false;
            }
            LinkedHashTreeMap.this.FlutterError(nodeColorUtils, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            LinkedHashTreeMap.this.clear();
        }
    }

    final class KeySet extends AbstractSet<K> {
        KeySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return LinkedHashTreeMap.this.ColorUtils;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<K> iterator() {
            return new LinkedHashTreeMap<K, V>.LinkedTreeMapIterator<K>() { // from class: com.airbnb.lottie.parser.moshi.LinkedHashTreeMap.KeySet.1
                {
                    LinkedHashTreeMap linkedHashTreeMap = LinkedHashTreeMap.this;
                }

                @Override // java.util.Iterator
                public K next() {
                    return IsEnabledMessageCompanion().ColorUtils;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return LinkedHashTreeMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            LinkedHashTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            LinkedHashTreeMap linkedHashTreeMap = LinkedHashTreeMap.this;
            Node<K, V> nodeFlutterError = linkedHashTreeMap.FlutterError(obj);
            if (nodeFlutterError != null) {
                linkedHashTreeMap.FlutterError(nodeFlutterError, true);
            }
            return nodeFlutterError != null;
        }
    }

    private Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        Node<K, V> nodeFlutterError = FlutterError(obj);
        if (nodeFlutterError != null) {
            FlutterError(nodeFlutterError, true);
        }
        if (nodeFlutterError != null) {
            return nodeFlutterError.Messages_gKt;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.ColorUtils;
    }
}
