export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Policy {
  id: string;
  accountId: string;
  ratePercent: number;
  updatedAt?: string;
  branchCode: string;
  region: string;
  limitAmount?: number;
  amount: number;
  term: number;
  note?: string;
  status: string;
  feeAmount: number;
  customerId?: string;
  approvedBy: string;
  dueDate: string;
  score?: number;
  active: boolean;
  currency: string;
  priority?: number;
  attempts: number;
  productCode: string;
  externalId?: string;
  createdAt: string;
  riskBand: string;
  effectiveDate?: string;
  reference: string;
  expiryDate: string;
  reasonCode?: string;
  channel: string;
}
