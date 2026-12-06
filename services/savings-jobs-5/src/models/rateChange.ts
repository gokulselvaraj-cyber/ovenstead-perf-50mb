export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface RateChange {
  id: string;
  priority: number;
  currency: string;
  effectiveDate?: string;
  branchCode: string;
  limitAmount: number;
  expiryDate?: string;
  score: number;
  riskBand: string;
  dueDate?: string;
  approvedBy: string;
  active: boolean;
  productCode?: string;
  customerId: string;
  channel: string;
  accountId?: string;
  note: string;
  status: string;
  term?: number;
  updatedAt: string;
  feeAmount: number;
  attempts?: number;
  externalId: string;
  ratePercent: number;
  amount?: number;
  createdAt: string;
  reference: string;
  reasonCode?: string;
  region: string;
}
