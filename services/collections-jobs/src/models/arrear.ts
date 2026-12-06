export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Arrear {
  id: string;
  status: string;
  customerId: string;
  priority?: number;
  ratePercent: number;
  attempts: number;
  region?: string;
  externalId: string;
  accountId: string;
  expiryDate?: string;
  channel: string;
  reasonCode: string;
  limitAmount?: number;
  score: number;
  updatedAt: string;
  active?: boolean;
  dueDate: string;
  currency: string;
  note?: string;
  productCode: string;
  feeAmount: number;
  createdAt?: string;
  reference: string;
  riskBand: string;
  amount?: number;
  term: number;
  effectiveDate: string;
  approvedBy?: string;
  branchCode: string;
}
