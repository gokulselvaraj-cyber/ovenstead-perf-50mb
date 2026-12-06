export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Offer {
  id: string;
  feeAmount: number;
  attempts: number;
  branchCode?: string;
  channel: string;
  dueDate: string;
  score?: number;
  accountId: string;
  riskBand: string;
  ratePercent?: number;
  region: string;
  reasonCode: string;
  effectiveDate?: string;
  updatedAt: string;
  externalId: string;
  currency?: string;
  limitAmount: number;
  term: number;
  amount?: number;
  createdAt: string;
  productCode: string;
  expiryDate?: string;
  approvedBy: string;
  priority: number;
  customerId?: string;
  reference: string;
  status: string;
  note?: string;
  active: boolean;
}
