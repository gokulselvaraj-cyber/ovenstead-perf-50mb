export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Policy {
  id: string;
  active: boolean;
  currency: string;
  score?: number;
  status: string;
  feeAmount: number;
  limitAmount?: number;
  riskBand: string;
  ratePercent: number;
  channel?: string;
  reference: string;
  priority: number;
  attempts?: number;
  dueDate: string;
  createdAt: string;
  reasonCode?: string;
  expiryDate: string;
  externalId: string;
  note?: string;
  productCode: string;
  accountId: string;
  customerId?: string;
  term: number;
  amount: number;
  effectiveDate?: string;
  branchCode: string;
  updatedAt: string;
  approvedBy?: string;
  region: string;
}
