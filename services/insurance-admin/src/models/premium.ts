export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Premium {
  id: string;
  customerId: string;
  active: boolean;
  reasonCode?: string;
  expiryDate: string;
  status: string;
  ratePercent?: number;
  reference: string;
  updatedAt: string;
  riskBand?: string;
  limitAmount: number;
  createdAt: string;
  accountId?: string;
  dueDate: string;
  region: string;
  score?: number;
  amount: number;
  feeAmount: number;
  term?: number;
  productCode: string;
  channel: string;
  effectiveDate?: string;
  currency: string;
  attempts: number;
  externalId?: string;
  branchCode: string;
  approvedBy: string;
  note?: string;
  priority: number;
}
