export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Counterparty {
  id: string;
  createdAt: string;
  customerId: string;
  ratePercent?: number;
  productCode: string;
  updatedAt: string;
  feeAmount?: number;
  limitAmount: number;
  dueDate: string;
  accountId?: string;
  channel: string;
  active: boolean;
  currency?: string;
  score: number;
  priority: number;
  effectiveDate?: string;
  approvedBy: string;
  expiryDate: string;
  term?: number;
  externalId: string;
  branchCode: string;
  reasonCode?: string;
  status: string;
  amount: number;
  attempts?: number;
  reference: string;
  note: string;
  region?: string;
  riskBand: string;
}
