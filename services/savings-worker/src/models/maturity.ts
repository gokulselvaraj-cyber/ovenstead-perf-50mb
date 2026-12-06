export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Maturity {
  id: string;
  accountId: string;
  reasonCode: string;
  score?: number;
  feeAmount: number;
  approvedBy: string;
  active?: boolean;
  ratePercent: number;
  reference: string;
  limitAmount?: number;
  note: string;
  currency: string;
  priority?: number;
  status: string;
  region: string;
  branchCode?: string;
  term: number;
  effectiveDate: string;
  attempts?: number;
  dueDate: string;
  productCode: string;
  expiryDate?: string;
  channel: string;
  updatedAt: string;
  externalId?: string;
  customerId: string;
  createdAt: string;
  riskBand?: string;
  amount: number;
}
