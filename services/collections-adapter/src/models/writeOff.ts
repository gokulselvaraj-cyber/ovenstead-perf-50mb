export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface WriteOff {
  id: string;
  reasonCode: string;
  branchCode: string;
  createdAt?: string;
  feeAmount: number;
  productCode: string;
  term?: number;
  score: number;
  channel: string;
  currency?: string;
  amount: number;
  dueDate: string;
  reference?: string;
  expiryDate: string;
  region: string;
  updatedAt?: string;
  status: string;
  ratePercent: number;
  active?: boolean;
  riskBand: string;
  note: string;
  priority?: number;
  accountId: string;
  effectiveDate: string;
  externalId?: string;
  customerId: string;
  limitAmount: number;
  approvedBy?: string;
  attempts: number;
}
