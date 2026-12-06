export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface WriteOff {
  id: string;
  externalId: string;
  ratePercent: number;
  effectiveDate?: string;
  feeAmount: number;
  riskBand: string;
  approvedBy?: string;
  reasonCode: string;
  status: string;
  priority?: number;
  region: string;
  score: number;
  attempts?: number;
  expiryDate: string;
  active: boolean;
  customerId?: string;
  limitAmount: number;
  term: number;
  note?: string;
  currency: string;
  channel: string;
  reference?: string;
  branchCode: string;
  productCode: string;
  amount?: number;
  dueDate: string;
  createdAt: string;
  updatedAt?: string;
  accountId: string;
}
