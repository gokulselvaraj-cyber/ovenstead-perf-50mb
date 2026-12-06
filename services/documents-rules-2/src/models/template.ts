export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Template {
  id: string;
  reasonCode: string;
  priority: number;
  branchCode?: string;
  externalId: string;
  status: string;
  riskBand?: string;
  limitAmount: number;
  dueDate: string;
  accountId?: string;
  note: string;
  channel: string;
  score?: number;
  feeAmount: number;
  customerId: string;
  attempts?: number;
  region: string;
  approvedBy: string;
  productCode?: string;
  updatedAt: string;
  reference: string;
  amount?: number;
  createdAt: string;
  effectiveDate: string;
  ratePercent?: number;
  term: number;
  currency: string;
  active?: boolean;
  expiryDate: string;
}
