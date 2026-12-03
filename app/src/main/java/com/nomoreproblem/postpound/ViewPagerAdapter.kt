package com.nomoreproblem.postpound

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class ViewPagerAdapter(activity: FragmentActivity, private val account: ClassUsers?) : FragmentStateAdapter(activity) {
    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> HomeFragment.newInstance(account)
            1 -> SearchFragment.newInstance(account)
            2 -> CreatePostFragment.newInstance(account)
            3 -> ChatFragment.newInstance(account)
            4 -> ProfileFragment.newInstance(account)
            else -> HomeFragment.newInstance(account)
        }
    }

    override fun getItemCount(): Int = 5

}