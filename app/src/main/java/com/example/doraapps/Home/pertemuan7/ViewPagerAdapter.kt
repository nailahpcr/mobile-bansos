package com.example.doraapps.Home.pertemuan7

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class ViewPagerAdapter(fragmentActivity: FragmentActivity) : FragmentStateAdapter(fragmentActivity) {
    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> SatuFragment()
            1 -> DuaFragment()
            2 -> TigaFragment()
            else -> SatuFragment()
        }
    }
}
