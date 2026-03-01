import { useDispatch } from 'react-redux';
import type { MagazaDispatch } from '@store/magaza';

export const useMagazaDispatch = () => useDispatch<MagazaDispatch>();
