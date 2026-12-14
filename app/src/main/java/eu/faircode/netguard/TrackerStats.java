package eu.faircode.netguard;

/*
    TrackShield: contador en memoria de los rastreadores bloqueados.
    Los datos no se guardan en disco ni salen del teléfono.

    This file is part of TrackShield, a modified version of NetGuard.

    NetGuard is free software: you can redistribute it and/or modify
    it under the terms of the GNU General Public License as published by
    the Free Software Foundation, either version 3 of the License, or
    (at your option) any later version.

    NetGuard is distributed in the hope that it will be useful,
    but WITHOUT ANY WARRANTY; without even the implied warranty of
    MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
    GNU General Public License for more details.

    You should have received a copy of the GNU General Public License
    along with NetGuard.  If not, see <http://www.gnu.org/licenses/>.

    Copyright 2015-2026 by Marcel Bokhorst (M66B)
*/

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TrackerStats {
    private static final int MAX_DOMAINS = 500;

    private static final Object lock = new Object();
    private static long total = 0;
    private static final Map<String, Integer> counts = new HashMap<>();

    private TrackerStats() {
    }

    public static void onBlocked(String domain) {
        if (domain == null)
            return;
        synchronized (lock) {
            total++;
            Integer c = counts.get(domain);
            if (c == null && counts.size() >= MAX_DOMAINS)
                return; // se sigue contando el total, pero no se guardan más nombres
            counts.put(domain, c == null ? 1 : c + 1);
        }
    }

    public static long getTotal() {
        synchronized (lock) {
            return total;
        }
    }

    /** Dominios bloqueados, del más frecuente al menos frecuente. */
    public static List<Map.Entry<String, Integer>> getTop() {
        List<Map.Entry<String, Integer>> list;
        synchronized (lock) {
            list = new ArrayList<>(counts.entrySet());
        }
        Collections.sort(list, new Comparator<Map.Entry<String, Integer>>() {
            @Override
            public int compare(Map.Entry<String, Integer> a, Map.Entry<String, Integer> b) {
                int c = b.getValue().compareTo(a.getValue());
                return c != 0 ? c : a.getKey().compareTo(b.getKey());
            }
        });
        return list;
    }

    public static void clear() {
        synchronized (lock) {
            total = 0;
            counts.clear();
        }
    }
}
