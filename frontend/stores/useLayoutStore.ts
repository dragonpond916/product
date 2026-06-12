"use client";

import { create } from "zustand";

type LayoutState = {
  isLnbOpen: boolean;
  closeLnb: () => void;
  openLnb: () => void;
  toggleLnb: () => void;
};

export const useLayoutStore = create<LayoutState>((set) => ({
  isLnbOpen: false,
  closeLnb: () => set({ isLnbOpen: false }),
  openLnb: () => set({ isLnbOpen: true }),
  toggleLnb: () => set((state) => ({ isLnbOpen: !state.isLnbOpen })),
}));
