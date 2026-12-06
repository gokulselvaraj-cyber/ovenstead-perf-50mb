export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Beneficiary {
  id: string;
  active: boolean;
  expiryDate: string;
  dueDate?: string;
  riskBand: string;
  status: string;
  note?: string;
  customerId: string;
  accountId: string;
  region?: string;
  updatedAt: string;
  reasonCode: string;
  createdAt?: string;
  score: number;
  ratePercent: number;
  productCode?: string;
  effectiveDate: string;
  currency: string;
  feeAmount?: number;
  term: number;
  reference: string;
  approvedBy?: string;
  limitAmount: number;
  attempts: number;
  channel?: string;
  externalId: string;
  branchCode: string;
  priority?: number;
  amount: number;
}
