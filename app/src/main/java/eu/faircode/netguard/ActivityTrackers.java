package eu.faircode.netguard;

/*
    TrackShield: pantalla con los rastreadores bloqueados en esta sesión.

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

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ActivityTrackers extends AppCompatActivity {
    private TextView tvTotal;
    private TextView tvEmpty;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        Util.setTheme(this);
        super.onCreate(savedInstanceState);

        getSupportActionBar().setTitle(R.string.trackers_list_title);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        int pad = (int) (16 * getResources().getDisplayMetrics().density);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(pad, pad, pad, pad);

        tvTotal = new TextView(this);
        tvTotal.setTextSize(18);
        root.addView(tvTotal);

        TextView tvNote = new TextView(this);
        tvNote.setText(R.string.trackers_note);
        tvNote.setTextSize(12);
        tvNote.setPadding(0, pad / 2, 0, pad / 2);
        root.addView(tvNote);

        tvEmpty = new TextView(this);
        tvEmpty.setText(R.string.trackers_empty);
        root.addView(tvEmpty);

        ListView list = new ListView(this);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, new ArrayList<String>());
        list.setAdapter(adapter);
        root.addView(list, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f));

        setContentView(root);
        refresh();
    }

    @Override
    protected void onResume() {
        super.onResume();
        refresh();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        menu.add(0, R.id.menu_refresh, 0, R.string.menu_refresh);
        menu.add(0, R.id.menu_clear, 1, R.string.menu_clear);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == android.R.id.home) {
            finish();
            return true;
        } else if (id == R.id.menu_refresh) {
            refresh();
            return true;
        } else if (id == R.id.menu_clear) {
            TrackerStats.clear();
            refresh();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void refresh() {
        tvTotal.setText(getString(R.string.trackers_summary_on, TrackerStats.getTotal()));

        List<String> rows = new ArrayList<>();
        for (Map.Entry<String, Integer> e : TrackerStats.getTop())
            rows.add(e.getKey() + "  ×" + e.getValue());

        adapter.clear();
        adapter.addAll(rows);
        adapter.notifyDataSetChanged();
        tvEmpty.setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
    }
}
