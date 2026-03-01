import { TypedUseSelectorHook, useDispatch, useSelector } from 'react-redux';
import type { KokDurum, MagazaDispatch } from '@store/magaza';

export const useKullaniciDispatch = () => useDispatch<MagazaDispatch>();
export const useDurumuSec: TypedUseSelectorHook<KokDurum> = useSelector;
